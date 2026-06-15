package com.optiprintai.optimization;

import com.optiprintai.util.GeometryUtils;
import com.optiprintai.util.Point2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

public class NestingEngine {

    private final Random random = new Random(42);

    public OptimizationResult optimize(List<PlacementSource> sources,
                                       double sheetWidth,
                                       double sheetHeight,
                                       double margin,
                                       int populationSize,
                                       int generations,
                                       boolean allowRotation) {
        List<List<PlacementSource>> population = seedPopulation(sources, populationSize);
        List<PlacementCandidate> bestPlacements = List.of();
        double bestFitness = -1;

        for (int generation = 0; generation < generations; generation++) {
            List<EvaluatedChromosome> evaluated = new ArrayList<>();
            for (List<PlacementSource> chromosome : population) {
                List<PlacementCandidate> placements = place(chromosome, sheetWidth, sheetHeight, margin, allowRotation);
                double utilization = utilization(placements, sheetWidth, sheetHeight);
                evaluated.add(new EvaluatedChromosome(chromosome, placements, utilization));
                if (utilization > bestFitness) {
                    bestFitness = utilization;
                    bestPlacements = placements;
                }
            }
            evaluated.sort(Comparator.comparingDouble(EvaluatedChromosome::fitness).reversed());
            population = evolve(evaluated, populationSize);
        }

        double waste = 100.0 - bestFitness;
        double materialSaved = Math.max(0.0, bestFitness * 0.75);
        double estimatedCostSavings = materialSaved * 0.5;
        long timeSavedSeconds = Math.max(30, (long) (sources.size() * 18L));
        return new OptimizationResult(bestPlacements, bestFitness, waste, materialSaved, estimatedCostSavings, timeSavedSeconds);
    }

    private List<List<PlacementSource>> seedPopulation(List<PlacementSource> sources, int populationSize) {
        List<List<PlacementSource>> population = new ArrayList<>();
        List<PlacementSource> sorted = new ArrayList<>(sources);
        sorted.sort(Comparator.comparingDouble(PlacementSource::area).reversed());
        population.add(sorted);
        while (population.size() < populationSize) {
            List<PlacementSource> shuffled = new ArrayList<>(sources);
            java.util.Collections.shuffle(shuffled, random);
            population.add(shuffled);
        }
        return population;
    }

    private List<PlacementSource> crossover(List<PlacementSource> a, List<PlacementSource> b) {
        int size = a.size();
        int cut = random.nextInt(Math.max(1, size));
        List<PlacementSource> child = new ArrayList<>(a.subList(0, cut));
        HashSet<Long> ids = new HashSet<>();
        for (PlacementSource source : child) {
            ids.add(source.shapeId());
        }
        for (PlacementSource source : b) {
            if (!ids.contains(source.shapeId())) {
                child.add(source);
            }
        }
        return child;
    }

    private List<List<PlacementSource>> evolve(List<EvaluatedChromosome> evaluated, int populationSize) {
        List<List<PlacementSource>> next = new ArrayList<>();
        int eliteCount = Math.min(4, evaluated.size());
        for (int i = 0; i < eliteCount; i++) {
            next.add(new ArrayList<>(evaluated.get(i).chromosome()));
        }
        while (next.size() < populationSize) {
            PlacementSource first = evaluated.get(random.nextInt(Math.max(1, evaluated.size() / 2 + 1))).chromosome().get(0);
            List<PlacementSource> parentA = evaluated.get(random.nextInt(evaluated.size())).chromosome();
            List<PlacementSource> parentB = evaluated.get(random.nextInt(evaluated.size())).chromosome();
            List<PlacementSource> child = crossover(parentA, parentB);
            if (random.nextDouble() < 0.35 && child.size() > 1) {
                int i = random.nextInt(child.size());
                int j = random.nextInt(child.size());
                PlacementSource tmp = child.get(i);
                child.set(i, child.get(j));
                child.set(j, tmp);
            }
            next.add(child);
        }
        return next;
    }

    private List<PlacementCandidate> place(List<PlacementSource> sources,
                                           double sheetWidth,
                                           double sheetHeight,
                                           double margin,
                                           boolean allowRotation) {
        List<PlacementCandidate> placements = new ArrayList<>();
        List<List<Point2D>> placedPolygons = new ArrayList<>();
        double cursorX = margin;
        double cursorY = margin;
        double rowHeight = 0;
        double usableWidth = sheetWidth - (margin * 2);
        double usableHeight = sheetHeight - (margin * 2);

        for (PlacementSource source : sources) {
            PlacementCandidate best = tryPlace(source, cursorX, cursorY, rowHeight, usableWidth, usableHeight, margin, allowRotation, placedPolygons);
            if (best == null) {
                cursorX = margin;
                cursorY += rowHeight + margin;
                rowHeight = 0;
                best = tryPlace(source, cursorX, cursorY, rowHeight, usableWidth, usableHeight, margin, allowRotation, placedPolygons);
            }
            if (best != null) {
                placements.add(best);
                placedPolygons.add(best.getPolygon());
                Rectangle2D bounds = GeometryUtils.bounds(best.getPolygon());
                cursorX = best.getX() + bounds.getWidth() + margin;
                rowHeight = Math.max(rowHeight, bounds.getHeight());
            }
        }
        return placements;
    }

    private PlacementCandidate tryPlace(PlacementSource source,
                                        double cursorX,
                                        double cursorY,
                                        double rowHeight,
                                        double usableWidth,
                                        double usableHeight,
                                        double margin,
                                        boolean allowRotation,
                                        List<List<Point2D>> placedPolygons) {
        double[] rotations = allowRotation ? new double[]{0, 90, 180, 270} : new double[]{0};
        for (double rotation : rotations) {
            List<Point2D> rotated = GeometryUtils.rotate(source.polygon(), rotation);
            Rectangle2D bounds = GeometryUtils.bounds(rotated);
            double x = cursorX;
            double y = cursorY;
            if (x + bounds.getWidth() > usableWidth + margin || y + bounds.getHeight() > usableHeight + margin) {
                continue;
            }
            List<Point2D> translated = GeometryUtils.translate(rotated, x - bounds.getX(), y - bounds.getY());
            boolean collision = false;
            for (List<Point2D> placed : placedPolygons) {
                if (GeometryUtils.intersects(translated, placed)) {
                    collision = true;
                    break;
                }
            }
            if (!collision) {
                return new PlacementCandidate(source.shapeId(), translated, x, y, rotation, source.area());
            }
        }
        return null;
    }

    private double utilization(List<PlacementCandidate> placements, double sheetWidth, double sheetHeight) {
        double usedArea = placements.stream().mapToDouble(PlacementCandidate::getArea).sum();
        return Math.min(99.9, (usedArea / (sheetWidth * sheetHeight)) * 100.0);
    }

    private record EvaluatedChromosome(List<PlacementSource> chromosome, List<PlacementCandidate> placements, double fitness) {
    }

    public record PlacementSource(long shapeId, List<Point2D> polygon, double area) {
    }
}
