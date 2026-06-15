package com.optiprintai.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "optimization_placements")
public class OptimizationPlacement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "job_id")
    private OptimizationJob job;

    @ManyToOne(optional = false)
    @JoinColumn(name = "shape_id")
    private ShapeDefinition shape;

    @Column(nullable = false)
    private double x;

    @Column(nullable = false)
    private double y;

    @Column(nullable = false)
    private double rotation;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String polygonJson;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public OptimizationJob getJob() { return job; }
    public void setJob(OptimizationJob job) { this.job = job; }
    public ShapeDefinition getShape() { return shape; }
    public void setShape(ShapeDefinition shape) { this.shape = shape; }
    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
    public double getRotation() { return rotation; }
    public void setRotation(double rotation) { this.rotation = rotation; }
    public String getPolygonJson() { return polygonJson; }
    public void setPolygonJson(String polygonJson) { this.polygonJson = polygonJson; }
}
