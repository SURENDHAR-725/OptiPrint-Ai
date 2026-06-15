package com.optiprintai.service;

import com.optiprintai.domain.OptimizationJob;
import com.optiprintai.domain.OptimizationPlacement;
import com.optiprintai.domain.OptimizationStatus;
import com.optiprintai.domain.ShapeDefinition;
import com.optiprintai.domain.ShapeUpload;
import com.optiprintai.domain.User;
import com.optiprintai.dto.OptimizationRequest;
import com.optiprintai.dto.OptimizationResponse;
import com.optiprintai.dto.PlacementDto;
import com.optiprintai.optimization.NestingEngine;
import com.optiprintai.optimization.OptimizationResult;
import com.optiprintai.repository.OptimizationJobRepository;
import com.optiprintai.repository.OptimizationPlacementRepository;
import com.optiprintai.repository.ShapeDefinitionRepository;
import com.optiprintai.repository.ShapeUploadRepository;
import com.optiprintai.repository.UserRepository;
import com.optiprintai.util.JsonUtils;
import com.optiprintai.util.Point2D;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OptimizationService {

    private final ShapeDefinitionRepository definitionRepository;
    private final ShapeUploadRepository uploadRepository;
    private final OptimizationJobRepository jobRepository;
    private final OptimizationPlacementRepository placementRepository;
    private final UserRepository userRepository;
    private final NestingEngine nestingEngine = new NestingEngine();

    public OptimizationService(ShapeDefinitionRepository definitionRepository,
                               ShapeUploadRepository uploadRepository,
                               OptimizationJobRepository jobRepository,
                               OptimizationPlacementRepository placementRepository,
                               UserRepository userRepository) {
        this.definitionRepository = definitionRepository;
        this.uploadRepository = uploadRepository;
        this.jobRepository = jobRepository;
        this.placementRepository = placementRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public OptimizationResponse optimize(Long userId, OptimizationRequest request) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        List<ShapeDefinition> definitions = definitionRepository.findAllById(request.getShapeIds());
        List<NestingEngine.PlacementSource> sources = definitions.stream().map(def -> {
            List<List<Double>> polygonDto = JsonUtils.fromJson(def.getPolygonJson(), List.class);
            List<Point2D> polygon = JsonUtils.polygonFromDto(polygonDto);
            return new NestingEngine.PlacementSource(def.getId(), polygon, def.getArea());
        }).collect(Collectors.toList());

        OptimizationResult result = nestingEngine.optimize(
                sources,
                request.getSheetWidth(),
                request.getSheetHeight(),
                request.getMargin(),
                request.getPopulationSize(),
                request.getGenerations(),
                Boolean.TRUE.equals(request.getAllowRotation()));

        OptimizationJob job = new OptimizationJob();
        job.setUser(user);
        job.setSheetWidth(request.getSheetWidth());
        job.setSheetHeight(request.getSheetHeight());
        job.setMargin(request.getMargin());
        job.setPopulationSize(request.getPopulationSize());
        job.setGenerations(request.getGenerations());
        job.setStatus(OptimizationStatus.COMPLETED);
        job.setUtilization(result.getUtilization());
        job.setWaste(result.getWaste());
        job.setMaterialSaved(result.getMaterialSaved());
        job.setEstimatedCostSavings(result.getEstimatedCostSavings());
        job.setTimeSavedSeconds(result.getTimeSavedSeconds());
        job.setResultJson("{}");
        job = jobRepository.save(job);

        List<PlacementDto> placements = result.getPlacements().stream().map(candidate -> {
            PlacementDto dto = new PlacementDto();
            dto.setShapeId(candidate.getShapeId());
            dto.setX(candidate.getX());
            dto.setY(candidate.getY());
            dto.setRotation(candidate.getRotation());
            dto.setPolygon(JsonUtils.polygonToDto(candidate.getPolygon()));
            OptimizationPlacement placement = new OptimizationPlacement();
            placement.setJob(job);
            placement.setShape(definitions.stream().filter(def -> def.getId().equals(candidate.getShapeId())).findFirst().orElseThrow());
            placement.setX(candidate.getX());
            placement.setY(candidate.getY());
            placement.setRotation(candidate.getRotation());
            placement.setPolygonJson(JsonUtils.toJson(dto.getPolygon()));
            placementRepository.save(placement);
            return dto;
        }).collect(Collectors.toList());

        OptimizationResponse response = new OptimizationResponse();
        response.setJobId(job.getId());
        response.setUtilization(result.getUtilization());
        response.setWaste(result.getWaste());
        response.setMaterialSaved(result.getMaterialSaved());
        response.setEstimatedCostSavings(result.getEstimatedCostSavings());
        response.setTimeSavedSeconds(result.getTimeSavedSeconds());
        response.setPlacements(placements);
        return response;
    }

    public List<OptimizationJob> history(Long userId) {
        return jobRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
