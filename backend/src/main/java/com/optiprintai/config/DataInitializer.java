package com.optiprintai.config;

import com.optiprintai.domain.User;
import com.optiprintai.domain.UserRole;
import com.optiprintai.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmailIgnoreCase("admin@optiprint.ai")) {
            User admin = new User();
            admin.setEmail("admin@optiprint.ai");
            admin.setName("System Admin");
            admin.setPasswordHash(passwordEncoder.encode("Admin@12345"));
            admin.setRole(UserRole.ADMIN);
            userRepository.save(admin);
        }
    }
}
