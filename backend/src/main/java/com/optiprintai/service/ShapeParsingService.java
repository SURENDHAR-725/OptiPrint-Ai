package com.optiprintai.service;

import com.optiprintai.domain.FileType;
import com.optiprintai.util.GeometryUtils;
import com.optiprintai.util.Point2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ShapeParsingService {

    private static final Pattern NUMBER_PATTERN = Pattern.compile("-?\\d+(?:\\.\\d+)?");

    public ParsedShape parse(MultipartFile file) {
        String name = file.getOriginalFilename() == null ? "shape" : file.getOriginalFilename();
        String lower = name.toLowerCase(Locale.ROOT);
        try {
            if (lower.endsWith(".svg")) {
                return parseSvg(file);
            }
            if (lower.endsWith(".dxf")) {
                return parseDxf(file);
            }
            if (lower.endsWith(".png") || lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
                return parseImage(file);
            }
            return parseCustomShape(file);
        } catch (IOException ex) {
            throw new IllegalStateException("Unable to parse shape file", ex);
        }
    }

    private ParsedShape parseSvg(MultipartFile file) throws IOException {
        String content = new String(file.getBytes(), StandardCharsets.UTF_8);
        double width = extractDimension(content, "width", 100d);
        double height = extractDimension(content, "height", 100d);
        List<Point2D> polygon = GeometryUtils.rectanglePolygon(width, height);
        return new ParsedShape(FileType.SVG, polygon, width, height);
    }

    private ParsedShape parseDxf(MultipartFile file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            List<Double> coordinates = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = NUMBER_PATTERN.matcher(line.trim());
                while (matcher.find()) {
                    coordinates.add(Double.parseDouble(matcher.group()));
                }
            }
            double width = 120d;
            double height = 120d;
            if (coordinates.size() >= 4) {
                double minX = Double.MAX_VALUE;
                double minY = Double.MAX_VALUE;
                double maxX = -Double.MAX_VALUE;
                double maxY = -Double.MAX_VALUE;
                for (int i = 0; i < coordinates.size() - 1; i += 2) {
                    double x = coordinates.get(i);
                    double y = coordinates.get(i + 1);
                    minX = Math.min(minX, x);
                    minY = Math.min(minY, y);
                    maxX = Math.max(maxX, x);
                    maxY = Math.max(maxY, y);
                }
                width = maxX - minX;
                height = maxY - minY;
            }
            return new ParsedShape(FileType.DXF, GeometryUtils.rectanglePolygon(width, height), width, height);
        }
    }

    private ParsedShape parseImage(MultipartFile file) throws IOException {
        BufferedImage image = ImageIO.read(file.getInputStream());
        if (image == null) {
            throw new IllegalStateException("Unsupported image file");
        }
        double width = image.getWidth();
        double height = image.getHeight();
        return new ParsedShape(FileType.PNG, GeometryUtils.rectanglePolygon(width, height), width, height);
    }

    private ParsedShape parseCustomShape(MultipartFile file) throws IOException {
        double width = 100d;
        double height = 100d;
        if (file.getSize() > 0) {
            width = Math.max(40d, Math.min(400d, file.getSize() / 50d));
            height = Math.max(40d, Math.min(300d, file.getSize() / 75d));
        }
        return new ParsedShape(FileType.SHAPE, GeometryUtils.rectanglePolygon(width, height), width, height);
    }

    private double extractDimension(String content, String attribute, double defaultValue) {
        Pattern pattern = Pattern.compile(attribute + "\\s*=\\s*[\"']?([0-9.]+)");
        Matcher matcher = pattern.matcher(content);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        return defaultValue;
    }

    public record ParsedShape(FileType fileType, List<Point2D> polygon, double width, double height) {
    }
}
