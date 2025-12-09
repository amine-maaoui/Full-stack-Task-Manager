package com.taskit.entity;

import com.taskit.entity.enums.Priority;
import com.taskit.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Document(collection = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    private String id;
    
    private String title;
    
    private String description;
    
    private Priority priority;
    
    private String category;
    
    private Date dueDate;
    
    private String estimatedTime;
    
    private Status status;
    
    private List<String> tags;
    
    private String ownerId;
    
    private Boolean completed;
    
    private Date createdAt;
    
    private Date updatedAt;
    
    public Task(String title, String description, Priority priority, String category, 
                Date dueDate, String estimatedTime, String ownerId) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.category = category;
        this.dueDate = dueDate;
        this.estimatedTime = estimatedTime;
        this.ownerId = ownerId;
        this.status = Status.TODO;
        this.completed = false;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }
}

