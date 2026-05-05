package com.example.smartHabitBackend.repository;

import com.example.smartHabitBackend.entity.HabitTrack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HabitTrackRepository extends JpaRepository<HabitTrack, Long> {
    List<HabitTrack> findByHabitHabitId(Long habitId);
}
