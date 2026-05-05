package com.example.smartHabitBackend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;


@Entity
@Table(name = "habits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long habitId;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties("habits")
    private User user;

    private String title;
    
    private String description;

    private String targetFrequency;

    private String preferredTime;

    @OneToMany(mappedBy = "habit", cascade = CascadeType.ALL)
    private List<HabitTrack> habitTracks;

    @OneToMany(mappedBy = "habit", cascade = CascadeType.ALL)
    private List<Prediction> predictions;
}
