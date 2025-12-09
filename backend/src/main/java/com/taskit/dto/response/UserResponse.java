package com.taskit.dto.response;

import com.taskit.entity.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private String id;
    private String username;
    private String email;
    private Role role;
    private String profilePicture;
    private String bio;
    private String timezone;
    private String language;
    private Boolean emailVerified;
    private Date createdAt;
    private Date updatedAt;
}
