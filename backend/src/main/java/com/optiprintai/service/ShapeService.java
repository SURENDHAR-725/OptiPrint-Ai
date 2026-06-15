package com.optiprintai.service;

import com.optiprintai.domain.ShapeDefinition;
import com.optiprintai.domain.ShapeUpload;
import com.optiprintai.domain.User;
import com.optiprintai.dto.ShapePreviewDto;
import com.optiprintai.repository.ShapeDefinitionRepository;
import com.optiprintai.repository.ShapeUploadRepository;
import com.optiprintai.repository.UserRepository;
import com.optiprintai.util.JsonUtils;
import com.optiprintai.util.Point2D;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ShapeService {

    private final StorageService storageService;
    private final ShapeParsingService parsingService;
    private final ShapeUploadRepository uploadRepository;
    private final ShapeDefinitionRepository definitionRepository;
    private final UserRepository userRepository;

    public ShapeService(StorageService storageService,
                        ShapeParsingService parsingService,
                        ShapeUploadRepository uploadRepository,
                        ShapeDefinitionRepository definitionRepository,
                        UserRepository userRepository) {
        this.storageService = storageService;
        this.parsingService = parsingService;
        this.uploadRepository = uploadRepository;
        this.definitionRepository = definitionRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ShapePreviewDto upload(Long userId, MultipartFile file) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        String stored = storageService.save(file);
        ShapeParsingService.ParsedShape parsed = parsingService.parse(file);

        ShapeUpload upload = new ShapeUpload();
        upload.setUser(user);
        upload.setOriginalFilename(file.getOriginalFilename() == null ? "shape" : file.getOriginalFilename());
        upload.setStoredFilename(stored);
        upload.setFileType(parsed.fileType());
        upload.setWidth(parsed.width());
        upload.setHeight(parsed.height());
        upload.setArea(parsed.width() * parsed.height());
        upload = uploadRepository.save(upload);

        ShapeDefinition definition = new ShapeDefinition();
        definition.setUpload(upload);
        definition.setPolygonJson(JsonUtils.toJson(JsonUtils.polygonToDto(parsed.polygon())));
        definition.setArea(parsed.width() * parsed.height());
        definition.setPerimeter(parsed.width() * 2 + parsed.height() * 2);
        definitionRepository.save(definition);

        ShapePreviewDto preview = new ShapePreviewDto();
        preview.setUploadId(upload.getId());
        preview.setFileName(upload.getOriginalFilename());
        preview.setFileType(upload.getFileType().name());
        preview.setWidth(upload.getWidth());
        preview.setHeight(upload.getHeight());
        preview.setArea(upload.getArea());
        preview.setPolygon(JsonUtils.polygonToDto(parsed.polygon()));
        return preview;
    }

    public List<ShapeUpload> uploadsForUser(Long userId) {
        return uploadRepository.findByUserIdOrderByUploadedAtDesc(userId);
    }

    public List<ShapeDefinition> definitionsForUploads(List<Long> shapeIds) {
        return definitionRepository.findAllById(shapeIds);
    }
}
