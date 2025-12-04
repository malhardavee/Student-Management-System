package com.LearningPath.Learning.Path.Service.impl;
import com.LearningPath.Learning.Path.Dto.AuthResponse;
import com.LearningPath.Learning.Path.Dto.LoginRequest;
import com.LearningPath.Learning.Path.Dto.RegisterRequest;
import com.LearningPath.Learning.Path.Entity.User;
import com.LearningPath.Learning.Path.Repository.UserRepository;
import com.LearningPath.Learning.Path.Security.JwtUtils;
import com.LearningPath.Learning.Path.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    @Override
    public String register(RegisterRequest request) {
        // Check if user email already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists!");
        }

        // Create new user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);

        return "User registered successfully!";
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        try {
            // Authenticate user
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            // Fetch user details
            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

            // Generate JWT token
            String token = jwtUtils.generateToken(user.getEmail(), user.getRole().name());

            return new AuthResponse(token, user.getRole().name());
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Invalid email or password");
        }
    }
}
