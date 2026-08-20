package com.studentos.roadmap.service;

import java.util.List;

import com.studentos.roadmap.dto.*;

public interface RoadmapService {

    RoadmapResponse addRoadmap(
            String email,
            RoadmapRequest request);

    List<RoadmapResponse>
    getRoadmaps(
            String email);

    RoadmapResponse updateRoadmap(
            Long roadmapId,
            String email,
            RoadmapRequest request);

    void deleteRoadmap(
            Long roadmapId,
            String email);
    
    void generateRoadmap(
            String email);
}