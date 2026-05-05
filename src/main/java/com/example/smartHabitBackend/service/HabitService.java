package com.example.smartHabitBackend.service;

import com.example.smartHabitBackend.entity.Habit;
import com.example.smartHabitBackend.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class HabitService {

    @Autowired
    private HabitRepository habitRepository;

    public Habit createHabit(Habit habit) {
        return habitRepository.save(habit);
    }

    public List<Habit> getHabitsByUserId(Long userId) {
        return habitRepository.findByUserUserId(userId);
    }

    public Habit getHabitById(Long id) {
        return habitRepository.findById(id).orElse(null);
    }

    public void deleteHabit(Long id) {
        habitRepository.deleteById(id);
    }
}
