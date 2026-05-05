package com.example.smartHabitBackend.service;

import com.example.smartHabitBackend.entity.HabitTrack;
import com.example.smartHabitBackend.repository.HabitTrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class HabitTrackService {

    @Autowired
    private HabitTrackRepository habitTrackRepository;

    public HabitTrack createHabitTrack(HabitTrack habitTrack) {
        return habitTrackRepository.save(habitTrack);
    }

    public List<HabitTrack> getTracksByHabitId(Long habitId) {
        return habitTrackRepository.findByHabitHabitId(habitId);
    }

    public void deleteHabitTrack(Long id) {
        habitTrackRepository.deleteById(id);
    }

    public HabitTrack getHabitTrackById(Long id) {
        return habitTrackRepository.findById(id).orElse(null);
    }

    public HabitTrack updateHabitTrack(Long id, HabitTrack habitTrack) {
        HabitTrack existingHabitTrack = habitTrackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("HabitTrack not found with id: " + id));
        existingHabitTrack.setCompleted(habitTrack.isCompleted());
        existingHabitTrack.setCompletionTime(habitTrack.getCompletionTime());
        existingHabitTrack.setNotes(habitTrack.getNotes());
        existingHabitTrack.setStatus(habitTrack.getStatus());
        return habitTrackRepository.save(existingHabitTrack);
    }
}
