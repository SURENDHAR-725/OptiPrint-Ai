package com.optiprintai.repository;

import com.optiprintai.domain.OptimizationPlacement;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OptimizationPlacementRepository extends JpaRepository<OptimizationPlacement, Long> {
    List<OptimizationPlacement> findByJobId(Long jobId);
}
