package com.optiprintai.repository;

import com.optiprintai.domain.ShapeDefinition;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShapeDefinitionRepository extends JpaRepository<ShapeDefinition, Long> {
    List<ShapeDefinition> findByUploadId(Long uploadId);
}
