package com.microservices.gateway.profileservice.config;

import com.microservices.gateway.profileservice.model.Profile;
import com.microservices.gateway.profileservice.util.FileUtils;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.core.io.FileSystemResource;
import com.microservices.gateway.profileservice.repository.ProfileRepository;

@Configuration
public class BatchConfig {

    private final FileUtils fileUtils;
    private final ProfileRepository profileRepository;

    public BatchConfig(FileUtils fileUtils, ProfileRepository profileRepository) {
        this.fileUtils = fileUtils;
        this.profileRepository = profileRepository;
    }

    @Bean
    public Job importUserJob(JobRepository jobRepository, Step step1) {
        return new JobBuilder("importUserJob", jobRepository)
                .start(step1)
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("step1", jobRepository)
                .<String, Profile>chunk(10, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .faultTolerant() // Xətaların idarə edilməsi üçün
                .retryLimit(3)   // 3 dəfə təkrar cəhd et
                .retry(Exception.class) // BURADA DÜZƏLİŞ EDİLDİ: Hansı xəta zamanı təkrar cəhd ediləcəyi bildirildi
                .build();
    }

    @Bean
    public ItemProcessor<String, Profile> processor() {
        return path -> {
            String content = fileUtils.parsePdfToText(path);
            Profile profile = new Profile();
            // Mətn çox uzun ola bilər, db üçün limitləyirik
            if (content != null) {
                profile.setBio(content.substring(0, Math.min(content.length(), 255)));
            }
            profile.setName("CV-dən oxundu");
            return profile;
        };
    }

    @Bean
    public ItemWriter<Profile> writer() {
        return items -> profileRepository.saveAll(items);
    }

    @Bean
    public FlatFileItemReader<String> reader() {
        return new FlatFileItemReaderBuilder<String>()
                .name("cvReader")
                .resource(new FileSystemResource("cv_list.txt"))
                .lineMapper((line, rowNum) -> line)
                .build();
    }
}