package com.project.fitness.Controller;

import com.project.fitness.Model.Recommendation;
import com.project.fitness.Service.RecomendationService;
import com.project.fitness.dto.RecommendationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecomendationController {

    private final RecomendationService recomendationService;


    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation(
            @RequestBody RecommendationRequest request  ){
        Recommendation recommendation = recomendationService.generateRecommendation(request);
        return ResponseEntity.ok(recommendation);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getUserRecommendation(
            @PathVariable String userId ){
            List<Recommendation> recommendationList = recomendationService.getUserRecommendation(userId);
        return ResponseEntity.ok(recommendationList);
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getActivityRecommendation(
            @PathVariable String activityId ){
            List<Recommendation> recommendationList = recomendationService.getActivityRecommendation(activityId);
        return ResponseEntity.ok(recommendationList);
    }
}
