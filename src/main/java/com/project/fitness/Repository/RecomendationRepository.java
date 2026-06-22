package com.project.fitness.Repository;

import com.project.fitness.Model.Recommendation;
import com.project.fitness.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecomendationRepository extends JpaRepository<Recommendation,String> {
    List<Recommendation> user(User user);

    List<Recommendation> findByUserId(String userId);

    List<Recommendation> findByActivityId(String activityId);
}
