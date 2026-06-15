package com.optiprintai.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "optimization_jobs")
public class OptimizationJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private double sheetWidth;

    @Column(nullable = false)
    private double sheetHeight;

    @Column(nullable = false)
    private double margin;

    @Column(nullable = false)
    private int populationSize;

    @Column(nullable = false)
    private int generations;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OptimizationStatus status = OptimizationStatus.PENDING;

    @Column(nullable = false)
    private double utilization;

    @Column(nullable = false)
    private double waste;

    @Column(nullable = false)
    private double materialSaved;

    @Column(nullable = false)
    private double estimatedCostSavings;

    @Column(nullable = false)
    private long timeSavedSeconds;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String resultJson = "{}";

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public double getSheetWidth() { return sheetWidth; }
    public void setSheetWidth(double sheetWidth) { this.sheetWidth = sheetWidth; }
    public double getSheetHeight() { return sheetHeight; }
    public void setSheetHeight(double sheetHeight) { this.sheetHeight = sheetHeight; }
    public double getMargin() { return margin; }
    public void setMargin(double margin) { this.margin = margin; }
    public int getPopulationSize() { return populationSize; }
    public void setPopulationSize(int populationSize) { this.populationSize = populationSize; }
    public int getGenerations() { return generations; }
    public void setGenerations(int generations) { this.generations = generations; }
    public OptimizationStatus getStatus() { return status; }
    public void setStatus(OptimizationStatus status) { this.status = status; }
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
    public String getResultJson() { return resultJson; }
    public void setResultJson(String resultJson) { this.resultJson = resultJson; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
