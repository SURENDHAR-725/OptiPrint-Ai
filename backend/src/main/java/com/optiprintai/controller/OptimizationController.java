package com.optiprintai.controller;

import com.optiprintai.dto.OptimizationRequest;
import com.optiprintai.dto.OptimizationResponse;
import com.optiprintai.repository.UserRepository;
import com.optiprintai.service.OptimizationService;
import com.optiprintai.service.PdfService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/optimizations")
public class OptimizationController {

    private final OptimizationService optimizationService;
    private final PdfService pdfService;
    private final UserRepository userRepository;

    public OptimizationController(OptimizationService optimizationService, PdfService pdfService, UserRepository userRepository) {
        this.optimizationService = optimizationService;
        this.pdfService = pdfService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<OptimizationResponse> optimize(@Valid @RequestBody OptimizationRequest request, Principal principal) {
        Long userId = userRepository.findByEmailIgnoreCase(principal.getName()).orElseThrow().getId();
        return ResponseEntity.ok(optimizationService.optimize(userId, request));
    }

    @GetMapping("/history")
    public ResponseEntity<List<?>> history(Principal principal) {
        Long userId = userRepository.findByEmailIgnoreCase(principal.getName()).orElseThrow().getId();
        return ResponseEntity.ok(optimizationService.history(userId));
    }

    @GetMapping("/{jobId}/pdf")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Long jobId) {
        byte[] pdf = pdfService.exportJob(jobId);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=optiprint-job-" + jobId + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
