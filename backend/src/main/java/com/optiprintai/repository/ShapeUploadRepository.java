package com.optiprintai.repository;

import com.optiprintai.domain.ShapeUpload;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShapeUploadRepository extends JpaRepository<ShapeUpload, Long> {
    List<ShapeUpload> findByUserIdOrderByUploadedAtDesc(Long userId);
}
