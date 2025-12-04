package com.LearningPath.Learning.Path.Service;

import com.LearningPath.Learning.Path.Dto.AuthResponse;
import com.LearningPath.Learning.Path.Dto.LoginRequest;
import com.LearningPath.Learning.Path.Dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
