package com.microservices.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class LoggingFilter {
    private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

    @Bean
    public GlobalFilter customGlobalFilter() {
        return (exchange, chain) -> {
            // Sorğu gələndə log yazır
            logger.info("Gateway log: Sorğu gəldi -> Path: {}", exchange.getRequest().getPath());

            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                // Cavab qayıdanda statusu log yazır
                logger.info("Gateway log: Sorğu bitdi -> Status: {}", exchange.getResponse().getStatusCode());
            }));
        };
    }
}