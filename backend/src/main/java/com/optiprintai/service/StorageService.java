package com.optiprintai.service;

import com.optiprintai.config.AppProperties;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class StorageService {

    private final Path uploadDir;

    public StorageService(AppProperties properties) {
        this.uploadDir = Paths.get(properties.getStorage().getUploadDir()).toAbsolutePath().normalize();
        try {
            Files.createDirectories(uploadDir);
        } catch (IOException ex) {
            throw new IllegalStateException("Unable to create upload directory", ex);
        }
    }

    public String save(MultipartFile file) {
        String original = file.getOriginalFilename() == null ? "upload" : file.getOriginalFilename();
        String stored = UUID.randomUUID() + "-" + original.replaceAll("[^a-zA-Z0-9._-]", "_");
        try {
            file.transferTo(uploadDir.resolve(stored));
            return stored;
        } catch (IOException ex) {
            throw new IllegalStateException("Unable to store file", ex);
        }
    }

    public Path resolve(String storedFilename) {
        return uploadDir.resolve(storedFilename).normalize();
    }
}
