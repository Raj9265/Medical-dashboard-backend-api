package com.medical.dashboard.config;

import com.medical.dashboard.entity.User;
import com.medical.dashboard.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@medicaldashboard.com");
            admin.setFullName("System Administrator");
            admin.setRole("ADMIN");
            admin.setEnabled(true);
            userRepository.save(admin);
            System.out.println("Default admin user created: admin/admin123");
        }
        
        // Create default user if not exists
        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setEmail("user@medicaldashboard.com");
            user.setFullName("David Nasralla");
            user.setRole("USER");
            user.setEnabled(true);
            userRepository.save(user);
            System.out.println("Default user created: user/user123");
        }
        
        // Create doctor user if not exists
        if (!userRepository.existsByUsername("doctor")) {
            User doctor = new User();
            doctor.setUsername("doctor");
            doctor.setPassword(passwordEncoder.encode("doctor123"));
            doctor.setEmail("doctor@medicaldashboard.com");
            doctor.setFullName("Dr. David Nasralla");
            doctor.setRole("USER");
            doctor.setEnabled(true);
            userRepository.save(doctor);
            System.out.println("Default doctor user created: doctor/doctor123");
        }
    }
}