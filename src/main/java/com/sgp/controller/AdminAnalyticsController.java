package com.sgp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.sgp.dto.DashboardSummaryDTO;
import com.sgp.service.AdminAnalyticsService;

@RestController
@RequestMapping("/api/admin/dashboard")
@RequiredArgsConstructor
public class AdminAnalyticsController {

    private final AdminAnalyticsService analyticsService;

    @GetMapping("/summary")
    public DashboardSummaryDTO getDashboardSummary() {
        return analyticsService.getDashboardSummary();
    }
}