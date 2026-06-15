package com.optiprintai.controller;

import com.optiprintai.domain.OptimizationJob;
import com.optiprintai.domain.User;
import com.optiprintai.dto.JobView;
import com.optiprintai.dto.UserView;
import com.optiprintai.repository.OptimizationJobRepository;
import com.optiprintai.repository.UserRepository;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final OptimizationJobRepository jobRepository;

    public AdminController(UserRepository userRepository, OptimizationJobRepository jobRepository) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserView>> users() {
        List<UserView> views = userRepository.findAll().stream().map(this::toUserView).toList();
        return ResponseEntity.ok(views);
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<JobView>> jobs() {
        List<JobView> views = jobRepository.findAll().stream().map(this::toJobView).toList();
        return ResponseEntity.ok(views);
    }

    private UserView toUserView(User user) {
        UserView view = new UserView();
        view.setId(user.getId());
        view.setName(user.getName());
        view.setEmail(user.getEmail());
        view.setRole(user.getRole().name());
        view.setEnabled(user.isEnabled());
        return view;
    }

    private JobView toJobView(OptimizationJob job) {
        JobView view = new JobView();
        view.setId(job.getId());
        view.setSheetWidth(job.getSheetWidth());
        view.setSheetHeight(job.getSheetHeight());
        view.setMargin(job.getMargin());
        view.setStatus(job.getStatus().name());
        view.setUtilization(job.getUtilization());
        view.setWaste(job.getWaste());
        view.setMaterialSaved(job.getMaterialSaved());
        view.setEstimatedCostSavings(job.getEstimatedCostSavings());
        view.setTimeSavedSeconds(job.getTimeSavedSeconds());
        view.setCreatedAt(job.getCreatedAt());
        return view;
    }
}
