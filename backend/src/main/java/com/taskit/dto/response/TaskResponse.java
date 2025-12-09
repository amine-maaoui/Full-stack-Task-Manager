package com.taskit.dto.response;

import com.taskit.entity.enums.Priority;
import com.taskit.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse {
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
}
