package com.taskit.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateUserRequest {
    @Size(max = 50, message = "Username must not exceed 50 characters")
    private String username;
    
    @Email(message = "Email must be valid")
    private String email;
    
    @Size(max = 500, message = "Bio must not exceed 500 characters")
    private String bio;
    
    private String timezone;
    
    private String language;
}
