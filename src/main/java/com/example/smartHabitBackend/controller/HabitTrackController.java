package com.example.smartHabitBackend.controller;

import com.example.smartHabitBackend.entity.HabitTrack;
import com.example.smartHabitBackend.service.HabitTrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/habit-tracks")
public class HabitTrackController {

    @Autowired
    private HabitTrackService habitTrackService;

    @PostMapping
    public HabitTrack createHabitTrack(@RequestBody HabitTrack habitTrack) {
        return habitTrackService.createHabitTrack(habitTrack);
    }

    @GetMapping("/habit/{habitId}")
    public List<HabitTrack> getTracksByHabitId(@PathVariable Long habitId) {
        return habitTrackService.getTracksByHabitId(habitId);
    }
}
