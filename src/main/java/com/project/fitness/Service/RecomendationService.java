package com.project.fitness.Service;

import com.project.fitness.Model.Activity;
import com.project.fitness.Model.Recommendation;
import com.project.fitness.Model.User;
import com.project.fitness.Repository.ActivityRepository;
import com.project.fitness.Repository.RecomendationRepository;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.dto.RecommendationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecomendationService {
    private final RecomendationRepository recommendationRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;

    public Recommendation generateRecommendation(RecommendationRequest request) {
        User user= userRepository.findById(request.getUserId())
                .orElseThrow(()->new RuntimeException("User not found "));

        Activity activity= activityRepository.findById(request.getActivityId())
                .orElseThrow(()->new RuntimeException("Acitvity not found "));

        Recommendation recommendation=Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(request.getImprovements())
                .suggestions(request.getSuggestions())
                .safety(request.getSafety())
                .build();

        Recommendation savedRecommendation=recommendationRepository.save(recommendation);
        return savedRecommendation;
    }

    public List<Recommendation> getUserRecommendation(String userId) {
            return recommendationRepository.findByUserId(userId);
    }

    public List<Recommendation> getActivityRecommendation(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }
}
