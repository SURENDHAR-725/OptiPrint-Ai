package com.optiprintai.util;

import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Path2D;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;

public final class GeometryUtils {

    private GeometryUtils() {
    }

    public static List<Point2D> rectanglePolygon(double width, double height) {
        List<Point2D> points = new ArrayList<>();
        points.add(new Point2D(0, 0));
        points.add(new Point2D(width, 0));
        points.add(new Point2D(width, height));
        points.add(new Point2D(0, height));
        return points;
    }

    public static double area(List<Point2D> polygon) {
        double sum = 0d;
        for (int i = 0; i < polygon.size(); i++) {
            Point2D current = polygon.get(i);
            Point2D next = polygon.get((i + 1) % polygon.size());
            sum += current.getX() * next.getY() - next.getX() * current.getY();
        }
        return Math.abs(sum) / 2.0;
    }

    public static double perimeter(List<Point2D> polygon) {
        double sum = 0d;
        for (int i = 0; i < polygon.size(); i++) {
            Point2D current = polygon.get(i);
            Point2D next = polygon.get((i + 1) % polygon.size());
            sum += Math.hypot(next.getX() - current.getX(), next.getY() - current.getY());
        }
        return sum;
    }

    public static Rectangle2D bounds(List<Point2D> polygon) {
        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double maxX = -Double.MAX_VALUE;
        double maxY = -Double.MAX_VALUE;
        for (Point2D point : polygon) {
            minX = Math.min(minX, point.getX());
            minY = Math.min(minY, point.getY());
            maxX = Math.max(maxX, point.getX());
            maxY = Math.max(maxY, point.getY());
        }
        return new Rectangle2D.Double(minX, minY, maxX - minX, maxY - minY);
    }

    public static List<Point2D> translate(List<Point2D> polygon, double x, double y) {
        List<Point2D> translated = new ArrayList<>(polygon.size());
        for (Point2D point : polygon) {
            translated.add(new Point2D(point.getX() + x, point.getY() + y));
        }
        return translated;
    }

    public static List<Point2D> rotate(List<Point2D> polygon, double angleDegrees) {
        Rectangle2D bounds = bounds(polygon);
        double cx = bounds.getCenterX();
        double cy = bounds.getCenterY();
        double radians = Math.toRadians(angleDegrees);
        List<Point2D> rotated = new ArrayList<>(polygon.size());
        for (Point2D point : polygon) {
            double translatedX = point.getX() - cx;
            double translatedY = point.getY() - cy;
            double rx = translatedX * Math.cos(radians) - translatedY * Math.sin(radians) + cx;
            double ry = translatedX * Math.sin(radians) + translatedY * Math.cos(radians) + cy;
            rotated.add(new Point2D(rx, ry));
        }
        return rotated;
    }

    public static boolean intersects(List<Point2D> first, List<Point2D> second) {
        Area area = new Area(toPath(first));
        area.intersect(new Area(toPath(second)));
        return !area.isEmpty();
    }

    public static Path2D toPath(List<Point2D> polygon) {
        Path2D path = new Path2D.Double();
        if (polygon.isEmpty()) {
            return path;
        }
        path.moveTo(polygon.get(0).getX(), polygon.get(0).getY());
        for (int i = 1; i < polygon.size(); i++) {
            path.lineTo(polygon.get(i).getX(), polygon.get(i).getY());
        }
        path.closePath();
        return path;
    }

    public static List<Point2D> fromPath(Path2D path) {
        List<Point2D> points = new ArrayList<>();
        PathIterator iterator = path.getPathIterator(null);
        double[] coords = new double[6];
        while (!iterator.isDone()) {
            int type = iterator.currentSegment(coords);
            if (type == PathIterator.SEG_MOVETO || type == PathIterator.SEG_LINETO) {
                points.add(new Point2D(coords[0], coords[1]));
            }
            iterator.next();
        }
        return points;
    }
}
