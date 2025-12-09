package com.taskit.controller;

import com.taskit.dto.response.ApiResponse;
import com.taskit.dto.response.NotificationResponse;
import com.taskit.security.CurrentUser;
import com.taskit.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class NotificationController {
    
    private final NotificationService notificationService;
    
    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getAllNotifications(@CurrentUser String userId) {
        List<NotificationResponse> notifications = notificationService.getAllNotifications(userId);
        return ResponseEntity.ok(notifications);
    }
    
    @PatchMapping("/{id}/read")
    public ResponseEntity<NotificationResponse> markAsRead(
            @PathVariable String id,
            @CurrentUser String userId) {
        NotificationResponse notification = notificationService.markAsRead(id, userId);
        return ResponseEntity.ok(notification);
    }
    
    @PatchMapping("/read-all")
    public ResponseEntity<ApiResponse> markAllAsRead(@CurrentUser String userId) {
        notificationService.markAllAsRead(userId);
        return ResponseEntity.ok(ApiResponse.success("All notifications marked as read"));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteNotification(
            @PathVariable String id,
            @CurrentUser String userId) {
        notificationService.deleteNotification(id, userId);
        return ResponseEntity.ok(ApiResponse.success("Notification deleted successfully"));
    }
}
