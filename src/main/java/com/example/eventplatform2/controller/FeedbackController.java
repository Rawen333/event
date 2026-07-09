package com.example.eventplatform2.controller;



import com.example.eventplatform2.dto.FeedbackRequestDTO;
import com.example.eventplatform2.entity.Feedback;
import com.example.eventplatform2.repository.FeedbackRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private final FeedbackRepository feedbackRepository;

    public FeedbackController(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    @PostMapping
    public Feedback create(@Valid @RequestBody FeedbackRequestDTO dto) {
        Feedback feedback = Feedback.builder()
                .userId(dto.getUserId())
                .eventId(dto.getEventId())
                .comment(dto.getComment())
                .rating(dto.getRating())
                .build();
        return feedbackRepository.save(feedback);
    }

    @GetMapping("/event/{eventId}")
    public List<Feedback> byEvent(@PathVariable Long eventId) {
        return feedbackRepository.findByEventId(eventId);
    }

    @GetMapping("/user/{userId}")
    public List<Feedback> byUser(@PathVariable Long userId) {
        return feedbackRepository.findByUserId(userId);
    }

    @GetMapping("/event/{eventId}/average")
    public Double average(@PathVariable Long eventId) {
        return feedbackRepository.findAverageRatingByEventId(eventId);
    }

    @PutMapping("/{id}")
    public Feedback update(@PathVariable Long id, @Valid @RequestBody FeedbackRequestDTO dto) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback introuvable avec id " + id));
        feedback.setComment(dto.getComment());
        feedback.setRating(dto.getRating());
        feedback.setUpdatedAt(java.time.LocalDateTime.now());
        return feedbackRepository.save(feedback);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        feedbackRepository.deleteById(id);
    }
}