package com.optiprintai.dto;

import java.time.Instant;

public class JobView {
    private Long id;
    private double sheetWidth;
    private double sheetHeight;
    private double margin;
    private String status;
    private double utilization;
    private double waste;
    private double materialSaved;
    private double estimatedCostSavings;
    private long timeSavedSeconds;
    private Instant createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getSheetWidth() { return sheetWidth; }
    public void setSheetWidth(double sheetWidth) { this.sheetWidth = sheetWidth; }
    public double getSheetHeight() { return sheetHeight; }
    public void setSheetHeight(double sheetHeight) { this.sheetHeight = sheetHeight; }
    public double getMargin() { return margin; }
    public void setMargin(double margin) { this.margin = margin; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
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
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
