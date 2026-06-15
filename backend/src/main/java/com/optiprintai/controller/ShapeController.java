package com.optiprintai.controller;

import com.optiprintai.dto.ShapePreviewDto;
import com.optiprintai.repository.UserRepository;
import com.optiprintai.service.ShapeService;
import java.security.Principal;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/shapes")
public class ShapeController {

    private final ShapeService shapeService;
    private final UserRepository userRepository;

    public ShapeController(ShapeService shapeService, UserRepository userRepository) {
        this.shapeService = shapeService;
        this.userRepository = userRepository;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ShapePreviewDto> upload(@RequestPart("file") MultipartFile file, Principal principal) {
        Long userId = userRepository.findByEmailIgnoreCase(principal.getName()).orElseThrow().getId();
        return ResponseEntity.ok(shapeService.upload(userId, file));
    }

    @GetMapping
    public ResponseEntity<List<?>> list(Principal principal) {
        Long userId = userRepository.findByEmailIgnoreCase(principal.getName()).orElseThrow().getId();
        return ResponseEntity.ok(shapeService.uploadsForUser(userId));
    }
}
