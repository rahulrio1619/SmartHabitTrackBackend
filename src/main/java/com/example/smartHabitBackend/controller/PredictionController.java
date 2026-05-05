package com.example.smartHabitBackend.controller;

import com.example.smartHabitBackend.entity.Prediction;
import com.example.smartHabitBackend.service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/predictions")
public class PredictionController {

    @Autowired
    private PredictionService predictionService;

    @PostMapping
    public Prediction createPrediction(@RequestBody Prediction prediction) {
        return predictionService.createPrediction(prediction);
    }

    @GetMapping("/habit/{habitId}")
    public List<Prediction> getPredictionsByHabitId(@PathVariable Long habitId) {
        return predictionService.getPredictionsByHabitId(habitId);
    }
}
