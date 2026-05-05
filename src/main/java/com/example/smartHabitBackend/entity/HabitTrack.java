package com.example.smartHabitBackend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "habit_tracks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HabitTrack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long habitTrackId;

    @ManyToOne
    @JoinColumn(name = "habit_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"habitTracks", "predictions", "user"})
    private Habit habit;

    private boolean completed;

    private LocalDateTime completionTime;

    private String notes;

    private String status;
}
