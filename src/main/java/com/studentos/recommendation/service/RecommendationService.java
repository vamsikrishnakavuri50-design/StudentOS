package com.studentos.recommendation.service;

import com.studentos.recommendation.dto.
RecommendationResponse;

public interface RecommendationService {

    RecommendationResponse
    getRecommendation(
            String email);
}