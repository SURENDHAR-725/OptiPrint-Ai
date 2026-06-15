package com.optiprintai.repository;

import com.optiprintai.domain.OptimizationJob;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OptimizationJobRepository extends JpaRepository<OptimizationJob, Long> {
    List<OptimizationJob> findByUserIdOrderByCreatedAtDesc(Long userId);
}
