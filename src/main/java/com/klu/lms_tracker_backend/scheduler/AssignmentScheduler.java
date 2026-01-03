package com.klu.lms_tracker_backend.scheduler;

import com.klu.lms_tracker_backend.service.PythonApiService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AssignmentScheduler {

    private final PythonApiService pythonApiService;

    public AssignmentScheduler(PythonApiService pythonApiService) {
        this.pythonApiService = pythonApiService;
    }

    // Runs every 30 seconds (for testing)
    @Scheduled(fixedRate = 30000)
    public void syncAssignments() {
        System.out.println("⏰ Scheduler running...");
        pythonApiService.fetchAssignments();
    }
}