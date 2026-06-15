package com.optiprintai.dto;

import java.util.List;

public class PlacementDto {

        private Long shapeId;
        private double x;
        private double y;
        private double rotation;
        private List<List<Double>> polygon;

        public Long getShapeId() { return shapeId; }
        public void setShapeId(Long shapeId) { this.shapeId = shapeId; }
        public double getX() { return x; }
        public void setX(double x) { this.x = x; }
        public double getY() { return y; }
        public void setY(double y) { this.y = y; }
        public double getRotation() { return rotation; }
        public void setRotation(double rotation) { this.rotation = rotation; }
        public List<List<Double>> getPolygon() { return polygon; }
        public void setPolygon(List<List<Double>> polygon) { this.polygon = polygon; }
}
