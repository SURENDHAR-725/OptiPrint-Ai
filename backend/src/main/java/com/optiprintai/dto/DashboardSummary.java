package com.optiprintai.dto;

public class DashboardSummary {
    private long totalUploads;
    private long totalJobs;
    private double averageUtilization;
    private double totalMaterialSaved;
    private double totalEstimatedCostSavings;

    public long getTotalUploads() { return totalUploads; }
    public void setTotalUploads(long totalUploads) { this.totalUploads = totalUploads; }
    public long getTotalJobs() { return totalJobs; }
    public void setTotalJobs(long totalJobs) { this.totalJobs = totalJobs; }
    public double getAverageUtilization() { return averageUtilization; }
    public void setAverageUtilization(double averageUtilization) { this.averageUtilization = averageUtilization; }
    public double getTotalMaterialSaved() { return totalMaterialSaved; }
    public void setTotalMaterialSaved(double totalMaterialSaved) { this.totalMaterialSaved = totalMaterialSaved; }
    public double getTotalEstimatedCostSavings() { return totalEstimatedCostSavings; }
    public void setTotalEstimatedCostSavings(double totalEstimatedCostSavings) { this.totalEstimatedCostSavings = totalEstimatedCostSavings; }
}
