package com.microservices.gateway.feedbackservice.controller;

import com.microservices.gateway.feedbackservice.model.Feedback;
import com.microservices.gateway.feedbackservice.repository.FeedbackRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private final FeedbackRepository repository;

    // Sadece mövcud olan repository-ni daxil edirik, əlavə xətalı service-ə ehtiyac yoxdur
    public FeedbackController(FeedbackRepository repository) {
        this.repository = repository;
    }

    // 1. Feedback Yaratmaq (POST) -> http://localhost:8082/feedback
    @PostMapping
    public ResponseEntity<Feedback> createFeedback(@RequestBody Feedback feedback) {
        Feedback savedFeedback = repository.save(feedback);
        return ResponseEntity.ok(savedFeedback);
    }

    // 2. Bütün Feedback-ləri Listələmək (GET) -> http://localhost:8082/feedback
    @GetMapping
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        List<Feedback> feedbacks = repository.findAll();
        return ResponseEntity.ok(feedbacks);
    }

    // 3. İstifadəçi ID-sinə görə filtrləmək (GET) -> http://localhost:8082/feedback/user?userId=1
    @GetMapping("/user")
    public ResponseEntity<List<Feedback>> getFeedbacksByUserId(@RequestParam("userId") Long userId) {
        List<Feedback> userFeedbacks = repository.findByUserId(userId);
        return ResponseEntity.ok(userFeedbacks);
    }
}