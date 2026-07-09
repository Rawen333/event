package com.example.eventplatform2.repository;



import com.example.eventplatform2.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    List<Feedback> findByEventId(Long eventId);
    List<Feedback> findByUserId(Long userId);
    Optional<Feedback> findByUserIdAndEventId(Long userId, Long eventId);

    @Query("SELECT AVG(f.rating) FROM Feedback f WHERE f.eventId = :eventId")
    Double findAverageRatingByEventId(Long eventId);
}