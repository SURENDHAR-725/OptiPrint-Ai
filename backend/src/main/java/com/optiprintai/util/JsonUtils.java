package com.optiprintai.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

public final class JsonUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    public static String toJson(Object value) {
        try {
            return MAPPER.writeValueAsString(value);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Unable to serialize JSON", ex);
        }
    }

    public static <T> T fromJson(String json, Class<T> type) {
        try {
            return MAPPER.readValue(json, type);
        } catch (JsonProcessingException ex) {
            throw new IllegalStateException("Unable to parse JSON", ex);
        }
    }

    public static List<List<Double>> polygonToDto(List<Point2D> polygon) {
        return polygon.stream().map(point -> List.of(point.getX(), point.getY())).toList();
    }

    public static List<Point2D> polygonFromDto(List<List<Double>> polygon) {
        return polygon.stream().map(p -> new Point2D(p.get(0), p.get(1))).toList();
    }

    public static ObjectMapper mapper() {
        return MAPPER;
    }
}
