package com.optiprintai.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class SheetSettingsRequest {

        @NotNull
        @Min(1)
        private Double sheetWidth;

        @NotNull
        @Min(1)
        private Double sheetHeight;

        @NotNull
        @Min(0)
        private Double margin;

        @Min(1)
        private Integer populationSize;

        @Min(1)
        private Integer generations;

        private Boolean allowRotation;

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
