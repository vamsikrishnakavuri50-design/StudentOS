package com.studentos.dashboard.service;

import com.studentos.dashboard.dto.DashboardResponse;

public interface DashboardService {

    DashboardResponse getDashboard(
            String email);

}