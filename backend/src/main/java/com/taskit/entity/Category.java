package com.taskit.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    @Id
    private String id;
    
    private String name;
    
    private String userId;
    
    private Date createdAt;
    
    public Category(String name, String userId) {
        this.name = name;
        this.userId = userId;
        this.createdAt = new Date();
    }
}

