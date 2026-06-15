package com.optiprintai.optimization;

import java.util.List;

public class OptimizationResult {

    private final List<PlacementCandidate> placements;
    private final double utilization;
    private final double waste;
    private final double materialSaved;
    private final double estimatedCostSavings;
    private final long timeSavedSeconds;

    public OptimizationResult(List<PlacementCandidate> placements,
                              double utilization,
                              double waste,
                              double materialSaved,
                              double estimatedCostSavings,
                              long timeSavedSeconds) {
        this.placements = placements;
        this.utilization = utilization;
        this.waste = waste;
        this.materialSaved = materialSaved;
        this.estimatedCostSavings = estimatedCostSavings;
        this.timeSavedSeconds = timeSavedSeconds;
    }

    public List<PlacementCandidate> getPlacements() { return placements; }
    public double getUtilization() { return utilization; }
    public double getWaste() { return waste; }
    public double getMaterialSaved() { return materialSaved; }
    public double getEstimatedCostSavings() { return estimatedCostSavings; }
    public long getTimeSavedSeconds() { return timeSavedSeconds; }
}
