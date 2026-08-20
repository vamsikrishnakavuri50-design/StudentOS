package com.studentos.analytics.service;

import com.studentos.analytics.dto.AnalyticsResponse;

public interface AnalyticsService {

    AnalyticsResponse getAnalytics(
            String email);
}