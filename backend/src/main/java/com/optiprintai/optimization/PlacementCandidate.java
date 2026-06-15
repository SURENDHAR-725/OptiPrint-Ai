package com.optiprintai.optimization;

import com.optiprintai.util.Point2D;
import java.util.List;

public class PlacementCandidate {

    private final long shapeId;
    private final List<Point2D> polygon;
    private final double x;
    private final double y;
    private final double rotation;
    private final double area;

    public PlacementCandidate(long shapeId, List<Point2D> polygon, double x, double y, double rotation, double area) {
        this.shapeId = shapeId;
        this.polygon = polygon;
        this.x = x;
        this.y = y;
        this.rotation = rotation;
        this.area = area;
    }

    public long getShapeId() { return shapeId; }
    public List<Point2D> getPolygon() { return polygon; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getRotation() { return rotation; }
    public double getArea() { return area; }
}
