package com.taskit.controller;

import com.taskit.dto.request.UpdateUserRequest;
import com.taskit.dto.response.ApiResponse;
import com.taskit.dto.response.TaskResponse;
import com.taskit.dto.response.UserResponse;
import com.taskit.security.CurrentUser;
import com.taskit.service.TaskService;
import com.taskit.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class AdminController {
    
    private final UserService userService;
    private final TaskService taskService;
    
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        List<UserResponse> users = userService.getAllUsers();
        List<TaskResponse> tasks = taskService.getAllTasksForAdmin();
        
        Map<String, Object> dashboard = Map.of(
                "totalUsers", users.size(),
                "totalTasks", tasks.size(),
                "recentUsers", users.stream().limit(5).toList(),
                "recentTasks", tasks.stream().limit(5).toList()
        );
        
        return ResponseEntity.ok(dashboard);
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable String id) {
        UserResponse user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }
    
    @PutMapping("/users/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable String id,
            @RequestBody UpdateUserRequest request) {
        UserResponse user = userService.updateUser(id, request);
        return ResponseEntity.ok(user);
    }
    
    @DeleteMapping("/users/{id}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable String id) {
        userService.deleteAccount(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully"));
    }
    
    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = taskService.getAllTasksForAdmin();
        return ResponseEntity.ok(tasks);
    }
    
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<ApiResponse> deleteTask(@PathVariable String id) {
        taskService.deleteTaskForAdmin(id);
        return ResponseEntity.ok(ApiResponse.success("Task deleted successfully"));
    }
}
