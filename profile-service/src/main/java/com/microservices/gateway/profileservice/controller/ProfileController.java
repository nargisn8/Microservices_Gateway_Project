package com.microservices.gateway.profileservice.controller;

import com.microservices.gateway.profileservice.dto.ProfileResponse;
import com.microservices.gateway.profileservice.repository.ProfileRepository;
import com.microservices.gateway.profileservice.service.ProfileService;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.web.bind.annotation.*;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/profiles")
public class ProfileController {

    private final JobLauncher jobLauncher;
    private final Job importUserJob;
    private final ProfileRepository repository;
    private final ProfileService profileService; // Bizim yeni service sinfimiz

    // Constructor-a profileService-i də əlavə edirik
    public ProfileController(ProfileRepository repository, JobLauncher jobLauncher, Job importUserJob, ProfileService profileService) {
        this.repository = repository;
        this.jobLauncher = jobLauncher;
        this.importUserJob = importUserJob;
        this.profileService = profileService;
    }

    @PostMapping("/run-batch")
    public String runBatch() {
        try {
            JobParameters params = new JobParametersBuilder()
                    .addLong("startAt", System.currentTimeMillis())
                    .toJobParameters();
            jobLauncher.run(importUserJob, params);
            return "Batch işi uğurla başladı!";
        } catch (Exception e) {
            return "Xəta baş verdi: " + e.getMessage();
        }
    }

    @GetMapping
    public java.util.List<com.microservices.gateway.profileservice.model.Profile> getAllProfiles() {
        return repository.findAll();
    }

    // BAX BU METOD ÇATIŞMIRDI - İNDİ ƏLAVƏ EDİRİK 🚀
    @GetMapping("/{id}")
    public ResponseEntity<ProfileResponse> getProfile(@PathVariable Long id) {
        return ResponseEntity.ok(profileService.getProfileWithFeedbacks(id));
    }

    // 1. CREATE (POST) -> http://localhost:8090/profiles
    @PostMapping
    public org.springframework.http.ResponseEntity<com.microservices.gateway.profileservice.model.Profile> createProfile(@RequestBody com.microservices.gateway.profileservice.model.Profile profile) {
        return org.springframework.http.ResponseEntity.ok(profileService.createProfile(profile));
    }

    // 2. UPDATE (PUT) -> http://localhost:8090/profiles/{id}
    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<com.microservices.gateway.profileservice.model.Profile> updateProfile(@PathVariable Long id, @RequestBody com.microservices.gateway.profileservice.model.Profile profile) {
        return org.springframework.http.ResponseEntity.ok(profileService.updateProfile(id, profile));
    }

    // 3. DELETE (DELETE) -> http://localhost:8090/profiles/{id}
    @DeleteMapping("/{id}")
    public org.springframework.http.ResponseEntity<String> deleteProfile(@PathVariable Long id) {
        profileService.deleteProfile(id);
        return org.springframework.http.ResponseEntity.ok("Profil uğurla silindi!");
    }
}