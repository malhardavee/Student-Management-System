package com.LearningPath.Learning.Path.Dto;

import com.LearningPath.Learning.Path.Entity.Enum.Role;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String email;
    private String password;
    private Role role;
}
