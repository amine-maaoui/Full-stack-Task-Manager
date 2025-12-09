package com.taskit.entity;

import com.taskit.entity.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    @Id
    private String id;
    
    private String userId;
    
    private NotificationType type;
    
    private String message;
    
    private Boolean read;
    
    private Date createdAt;
    
    public Notification(String userId, NotificationType type, String message) {
        this.userId = userId;
        this.type = type;
        this.message = message;
        this.read = false;
        this.createdAt = new Date();
    }
}

