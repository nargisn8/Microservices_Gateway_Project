package com.microservices.gateway.profileservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

// value hissəsinə feedback servisinin spring.application.name-ini yazırıq
@FeignClient(value = "feedback-service")
public interface FeedbackClient {

    @GetMapping("/feedback/user")
    List<Object> getFeedbacksByUserId(@RequestParam("userId") Long userId);
}