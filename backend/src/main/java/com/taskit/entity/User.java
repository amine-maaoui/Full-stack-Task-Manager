package com.taskit.entity;

import com.taskit.entity.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String username;
    
    @Indexed(unique = true)
    private String email;
    
    private String password;
    
    private Role role;
    
    private String profilePicture;
    
    private String bio;
    
    private String timezone;
    
    private String language;
    
    private Boolean emailVerified;
    
    private Date createdAt;
    
    private Date updatedAt;
    
    public User(String username, String email, String password, Role role) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
        this.timezone = "UTC";
        this.language = "English";
        this.emailVerified = false;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }
}

