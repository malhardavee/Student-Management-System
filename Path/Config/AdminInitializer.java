package com.LearningPath.Learning.Path.Config;

import com.LearningPath.Learning.Path.Entity.User;
import com.LearningPath.Learning.Path.Entity.Enum.Role;
import com.LearningPath.Learning.Path.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if admin already exists
        if(userRepository.findByEmail("lalit018@gmail.com").isEmpty()) {
            User admin = new User();
            admin.setUsername("Super Admin");
            admin.setEmail("lalit018@gmail.com");
            admin.setPassword(passwordEncoder.encode("lalit018")); 
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);
            System.out.println("Default Admin created: lalit018@gmail.com / lalit018");
        } else {
            System.out.println("⚡ Admin already exists, skipping creation.");
        }
    }
}
