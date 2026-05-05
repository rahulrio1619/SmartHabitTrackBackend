package com.example.smartHabitBackend.controller;

import com.example.smartHabitBackend.entity.Habit;
import com.example.smartHabitBackend.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habits")
public class HabitController {

    @Autowired
    private HabitService habitService;

    @PostMapping
    public Habit createHabit(@RequestBody Habit habit) {
        return habitService.createHabit(habit);
    }

    @GetMapping("/user/{userId}")
    public List<Habit> getHabitsByUserId(@PathVariable Long userId) {
        return habitService.getHabitsByUserId(userId);
    }

    @GetMapping("/{id}")
    public Habit getHabitById(@PathVariable Long id) {
        return habitService.getHabitById(id);
    }
}
