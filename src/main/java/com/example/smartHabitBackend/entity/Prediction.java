package com.example.smartHabitBackend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "predictions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prediction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long predictionId;

    @ManyToOne
    @JoinColumn(name = "habit_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"habitTracks", "predictions", "user"})
    private Habit habit;

    private LocalDate predictionDate;

    private Double consistencyScore;

    private String dropRisk;

    private String recommendedTime;

    private Double confidenceLevel;
}
