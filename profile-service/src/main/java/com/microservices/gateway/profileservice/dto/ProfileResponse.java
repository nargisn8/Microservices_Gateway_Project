package com.microservices.gateway.profileservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class ProfileResponse {
    private Long id;
    private String name;
    private String email;
    private String bio;
    // Profilin digər sahələri (məsələn, bio, şəkil linki və s. nəyin varsa bura əlavə et)

    private List<Object> feedbacks; // Digər servisdən gələcək rəylər bura oturacaq
}