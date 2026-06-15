package com.optiprintai.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class OptimizationRequest {

    @NotNull
    private List<Long> shapeIds;

    @NotNull
    private Double sheetWidth;

    @NotNull
    private Double sheetHeight;

    @NotNull
    private Double margin;

    private Integer populationSize = 24;
    private Integer generations = 18;
    private Boolean allowRotation = Boolean.TRUE;

    public List<Long> getShapeIds() { return shapeIds; }
    public void setShapeIds(List<Long> shapeIds) { this.shapeIds = shapeIds; }
    public Double getSheetWidth() { return sheetWidth; }
    public void setSheetWidth(Double sheetWidth) { this.sheetWidth = sheetWidth; }
    public Double getSheetHeight() { return sheetHeight; }
    public void setSheetHeight(Double sheetHeight) { this.sheetHeight = sheetHeight; }
    public Double getMargin() { return margin; }
    public void setMargin(Double margin) { this.margin = margin; }
    public Integer getPopulationSize() { return populationSize; }
    public void setPopulationSize(Integer populationSize) { this.populationSize = populationSize; }
    public Integer getGenerations() { return generations; }
    public void setGenerations(Integer generations) { this.generations = generations; }
    public Boolean getAllowRotation() { return allowRotation; }
    public void setAllowRotation(Boolean allowRotation) { this.allowRotation = allowRotation; }
}
