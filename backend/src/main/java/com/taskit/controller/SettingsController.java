package com.taskit.controller;

import com.taskit.dto.response.ApiResponse;
import com.taskit.entity.UserSettings;
import com.taskit.security.CurrentUser;
import com.taskit.service.UserSettingsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settings")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class SettingsController {
    
    private final UserSettingsService userSettingsService;
    
    @GetMapping
    public ResponseEntity<UserSettings> getSettings(@CurrentUser String userId) {
        UserSettings settings = userSettingsService.getUserSettings(userId);
        return ResponseEntity.ok(settings);
    }
    
    @PutMapping
    public ResponseEntity<UserSettings> updateSettings(
            @CurrentUser String userId,
            @RequestBody UserSettings settings) {
        UserSettings updatedSettings = userSettingsService.updateUserSettings(userId, settings);
        return ResponseEntity.ok(updatedSettings);
    }
    
    @PutMapping("/notifications")
    public ResponseEntity<UserSettings> updateNotificationSettings(
            @CurrentUser String userId,
            @RequestBody UserSettings settings) {
        UserSettings updatedSettings = userSettingsService.updateUserSettings(userId, settings);
        return ResponseEntity.ok(updatedSettings);
    }
    
    @PutMapping("/display")
    public ResponseEntity<UserSettings> updateDisplaySettings(
            @CurrentUser String userId,
            @RequestBody UserSettings settings) {
        UserSettings updatedSettings = userSettingsService.updateUserSettings(userId, settings);
        return ResponseEntity.ok(updatedSettings);
    }
    
    @PutMapping("/privacy")
    public ResponseEntity<UserSettings> updatePrivacySettings(
            @CurrentUser String userId,
            @RequestBody UserSettings settings) {
        UserSettings updatedSettings = userSettingsService.updateUserSettings(userId, settings);
        return ResponseEntity.ok(updatedSettings);
    }
    
    @PutMapping("/productivity")
    public ResponseEntity<UserSettings> updateProductivitySettings(
            @CurrentUser String userId,
            @RequestBody UserSettings settings) {
        UserSettings updatedSettings = userSettingsService.updateUserSettings(userId, settings);
        return ResponseEntity.ok(updatedSettings);
    }
    
    @PostMapping("/export")
    public ResponseEntity<ApiResponse> exportData(@CurrentUser String userId) {
        // TODO: Implement data export as JSON
        return ResponseEntity.ok(ApiResponse.success("Data export not yet implemented"));
    }
    
    @PostMapping("/export-csv")
    public ResponseEntity<ApiResponse> exportTasksCsv(@CurrentUser String userId) {
        // TODO: Implement CSV export
        return ResponseEntity.ok(ApiResponse.success("CSV export not yet implemented"));
    }
}
