package com.optiprintai.controller;

import com.optiprintai.dto.DashboardSummary;
import com.optiprintai.repository.UserRepository;
import com.optiprintai.service.OptimizationService;
import com.optiprintai.service.ShapeService;
import java.security.Principal;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ShapeService shapeService;
    private final OptimizationService optimizationService;
    private final UserRepository userRepository;

    public DashboardController(ShapeService shapeService, OptimizationService optimizationService, UserRepository userRepository) {
        this.shapeService = shapeService;
        this.optimizationService = optimizationService;
        this.userRepository = userRepository;
    }

    @GetMapping("/summary")
    public ResponseEntity<DashboardSummary> summary(Principal principal) {
        Long userId = userRepository.findByEmailIgnoreCase(principal.getName()).orElseThrow().getId();
        DashboardSummary summary = new DashboardSummary();
        summary.setTotalUploads(shapeService.uploadsForUser(userId).size());
        summary.setTotalJobs(optimizationService.history(userId).size());
        summary.setAverageUtilization(0d);
        summary.setTotalMaterialSaved(0d);
        summary.setTotalEstimatedCostSavings(0d);
        return ResponseEntity.ok(summary);
    }
}
