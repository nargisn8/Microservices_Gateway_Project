package com.microservices.gateway.feedbackservice.repository;

import com.microservices.gateway.feedbackservice.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    // Sənin Feedback modelində istifadəçi id-sini saxlayan sahənin adı nədirsə (məsələn, userId),
    // ona uyğun bu metodu yazırıq:
    List<Feedback> findByUsername(String username);
    List<Feedback> findByUserId(Long userId);
}