package com.example.smartHabitBackend.repository;

import com.example.smartHabitBackend.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PredictionRepository extends JpaRepository<Prediction, Long> {
    List<Prediction> findByHabitHabitId(Long habitId);
}
