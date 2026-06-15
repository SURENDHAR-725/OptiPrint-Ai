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
@Table(name = "shape_definitions")
public class ShapeDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "upload_id")
    private ShapeUpload upload;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String polygonJson;

    @Column(nullable = false)
    private double area;

    @Column(nullable = false)
    private double perimeter;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ShapeUpload getUpload() { return upload; }
    public void setUpload(ShapeUpload upload) { this.upload = upload; }
    public String getPolygonJson() { return polygonJson; }
    public void setPolygonJson(String polygonJson) { this.polygonJson = polygonJson; }
    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }
    public double getPerimeter() { return perimeter; }
    public void setPerimeter(double perimeter) { this.perimeter = perimeter; }
}
