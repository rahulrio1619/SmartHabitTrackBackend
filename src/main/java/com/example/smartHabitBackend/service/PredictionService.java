package com.example.smartHabitBackend.service;

import com.example.smartHabitBackend.entity.Prediction;
import com.example.smartHabitBackend.repository.PredictionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class PredictionService {

    @Autowired
    private PredictionRepository predictionRepository;

    public Prediction createPrediction(Prediction prediction) {
        return predictionRepository.save(prediction);
    }

    public List<Prediction> getPredictionsByHabitId(Long habitId) {
        return predictionRepository.findByHabitHabitId(habitId);
    }

    public void deletePrediction(Long id) {
        predictionRepository.deleteById(id);
    }

    public Prediction getPredictionById(Long id) {
        return predictionRepository.findById(id).orElse(null);
    }

    public Prediction updatePrediction(Long id, Prediction prediction) {
        Prediction existingPrediction = predictionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prediction not found with id: " + id));
        existingPrediction.setPredictionDate(prediction.getPredictionDate());
        existingPrediction.setConsistencyScore(prediction.getConsistencyScore());
        existingPrediction.setDropRisk(prediction.getDropRisk());
        existingPrediction.setRecommendedTime(prediction.getRecommendedTime());
        existingPrediction.setConfidenceLevel(prediction.getConfidenceLevel());
        return predictionRepository.save(existingPrediction);
    }
}
