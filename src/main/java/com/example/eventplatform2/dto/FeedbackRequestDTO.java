package com.example.eventplatform2.dto;



import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class FeedbackRequestDTO {
    @NotNull
    private Long userId;

    @NotNull
    private Long eventId;

    private String comment;

    @NotNull @Min(1) @Max(5)
    private Short rating;
}