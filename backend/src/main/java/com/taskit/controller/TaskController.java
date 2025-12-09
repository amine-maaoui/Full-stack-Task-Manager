package com.taskit.controller;

import com.taskit.dto.request.TaskRequest;
import com.taskit.dto.response.ApiResponse;
import com.taskit.dto.response.TaskResponse;
import com.taskit.dto.response.TaskStatisticsResponse;
import com.taskit.entity.enums.Priority;
import com.taskit.entity.enums.Status;
import com.taskit.security.CurrentUser;
import com.taskit.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class TaskController {
    
    private final TaskService taskService;
    
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(
            @CurrentUser String userId,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search) {
        List<TaskResponse> tasks = taskService.getAllTasks(userId, status, priority, category, search);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
            @PathVariable String id,
            @CurrentUser String userId) {
        TaskResponse task = taskService.getTaskById(id, userId);
        return ResponseEntity.ok(task);
    }
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @CurrentUser String userId,
            @Valid @RequestBody TaskRequest request) {
        TaskResponse task = taskService.createTask(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable String id,
            @CurrentUser String userId,
            @Valid @RequestBody TaskRequest request) {
        TaskResponse task = taskService.updateTask(id, request, userId);
        return ResponseEntity.ok(task);
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @PathVariable String id,
            @RequestParam Status status,
            @CurrentUser String userId) {
        TaskResponse task = taskService.updateTaskStatus(id, status, userId);
        return ResponseEntity.ok(task);
    }
    
    @PatchMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> completeTask(
            @PathVariable String id,
            @CurrentUser String userId) {
        TaskResponse task = taskService.completeTask(id, userId);
        return ResponseEntity.ok(task);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteTask(
            @PathVariable String id,
            @CurrentUser String userId) {
        taskService.deleteTask(id, userId);
        return ResponseEntity.ok(ApiResponse.success("Task deleted successfully"));
    }
    
    @GetMapping("/statistics")
    public ResponseEntity<TaskStatisticsResponse> getTaskStatistics(@CurrentUser String userId) {
        TaskStatisticsResponse statistics = taskService.getTaskStatistics(userId);
        return ResponseEntity.ok(statistics);
    }
}
