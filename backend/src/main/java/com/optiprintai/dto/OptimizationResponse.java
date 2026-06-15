package com.optiprintai.dto;

import java.util.List;

public class OptimizationResponse {

    private Long jobId;
    private double utilization;
    private double waste;
    private double materialSaved;
    private double estimatedCostSavings;
    private long timeSavedSeconds;
    private List<PlacementDto> placements;

    public Long getJobId() { return jobId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public double getUtilization() { return utilization; }
    public void setUtilization(double utilization) { this.utilization = utilization; }
    public double getWaste() { return waste; }
    public void setWaste(double waste) { this.waste = waste; }
    public double getMaterialSaved() { return materialSaved; }
    public void setMaterialSaved(double materialSaved) { this.materialSaved = materialSaved; }
    public double getEstimatedCostSavings() { return estimatedCostSavings; }
    public void setEstimatedCostSavings(double estimatedCostSavings) { this.estimatedCostSavings = estimatedCostSavings; }
    public long getTimeSavedSeconds() { return timeSavedSeconds; }
    public void setTimeSavedSeconds(long timeSavedSeconds) { this.timeSavedSeconds = timeSavedSeconds; }
    public List<PlacementDto> getPlacements() { return placements; }
    public void setPlacements(List<PlacementDto> placements) { this.placements = placements; }
}
