package com.optiprintai.dto;

import java.util.List;

public class ShapePreviewDto {

        private Long uploadId;
        private String fileName;
        private String fileType;
        private double width;
        private double height;
        private double area;
        private List<List<Double>> polygon;

        public Long getUploadId() { return uploadId; }
        public void setUploadId(Long uploadId) { this.uploadId = uploadId; }
        public String getFileName() { return fileName; }
        public void setFileName(String fileName) { this.fileName = fileName; }
        public String getFileType() { return fileType; }
        public void setFileType(String fileType) { this.fileType = fileType; }
        public double getWidth() { return width; }
        public void setWidth(double width) { this.width = width; }
        public double getHeight() { return height; }
        public void setHeight(double height) { this.height = height; }
        public double getArea() { return area; }
        public void setArea(double area) { this.area = area; }
        public List<List<Double>> getPolygon() { return polygon; }
        public void setPolygon(List<List<Double>> polygon) { this.polygon = polygon; }
}
