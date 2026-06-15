package com.optiprintai.dto;

public class AnalyticsSummary {
    private double materialSaved;
    private double estimatedCostSavings;
    private long timeSavedSeconds;
    private double utilization;
    private double waste;

    public double getMaterialSaved() { return materialSaved; }
    public void setMaterialSaved(double materialSaved) { this.materialSaved = materialSaved; }
    public double getEstimatedCostSavings() { return estimatedCostSavings; }
    public void setEstimatedCostSavings(double estimatedCostSavings) { this.estimatedCostSavings = estimatedCostSavings; }
    public long getTimeSavedSeconds() { return timeSavedSeconds; }
    public void setTimeSavedSeconds(long timeSavedSeconds) { this.timeSavedSeconds = timeSavedSeconds; }
    public double getUtilization() { return utilization; }
    public void setUtilization(double utilization) { this.utilization = utilization; }
    public double getWaste() { return waste; }
    public void setWaste(double waste) { this.waste = waste; }
}
