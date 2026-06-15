package com.optiprintai.service;

import com.optiprintai.domain.OptimizationJob;
import com.optiprintai.domain.OptimizationPlacement;
import com.optiprintai.domain.ShapeDefinition;
import com.optiprintai.repository.OptimizationJobRepository;
import com.optiprintai.repository.OptimizationPlacementRepository;
import com.optiprintai.repository.ShapeDefinitionRepository;
import com.optiprintai.util.JsonUtils;
import java.awt.Color;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.springframework.stereotype.Service;

@Service
public class PdfService {

    private final OptimizationJobRepository jobRepository;
    private final OptimizationPlacementRepository placementRepository;
    private final ShapeDefinitionRepository definitionRepository;

    public PdfService(OptimizationJobRepository jobRepository,
                      OptimizationPlacementRepository placementRepository,
                      ShapeDefinitionRepository definitionRepository) {
        this.jobRepository = jobRepository;
        this.placementRepository = placementRepository;
        this.definitionRepository = definitionRepository;
    }

    public byte[] exportJob(Long jobId) {
        OptimizationJob job = jobRepository.findById(jobId).orElseThrow(() -> new IllegalArgumentException("Job not found"));
        List<OptimizationPlacement> placements = placementRepository.findByJobId(jobId);
        try (PDDocument document = new PDDocument(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PDPage page = new PDPage(new PDRectangle((float) job.getSheetWidth(), (float) job.getSheetHeight()));
            document.addPage(page);
            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.setStrokingColor(Color.DARK_GRAY);
                contentStream.addRect(0, 0, (float) job.getSheetWidth(), (float) job.getSheetHeight());
                contentStream.stroke();

                for (OptimizationPlacement placement : placements) {
                    List<List<Double>> polygon = JsonUtils.fromJson(placement.getPolygonJson(), List.class);
                    List<double[]> points = polygon.stream().map(p -> new double[]{p.get(0), p.get(1)}).collect(Collectors.toList());
                    if (points.size() >= 3) {
                        contentStream.setStrokingColor(Color.BLUE);
                        contentStream.moveTo((float) points.get(0)[0], (float) points.get(0)[1]);
                        for (int i = 1; i < points.size(); i++) {
                            contentStream.lineTo((float) points.get(i)[0], (float) points.get(i)[1]);
                        }
                        contentStream.closePath();
                        contentStream.stroke();
                    }
                }
            }
            document.save(out);
            return out.toByteArray();
        } catch (IOException ex) {
            throw new IllegalStateException("Unable to generate PDF", ex);
        }
    }
}
