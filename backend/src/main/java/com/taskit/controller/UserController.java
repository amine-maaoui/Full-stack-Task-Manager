package com.taskit.controller;

import com.taskit.dto.request.ChangePasswordRequest;
import com.taskit.dto.request.UpdateUserRequest;
import com.taskit.dto.response.ApiResponse;
import com.taskit.dto.response.UserResponse;
import com.taskit.security.CurrentUser;
import com.taskit.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class UserController {
    
    private final UserService userService;
    
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(@CurrentUser String userId) {
        UserResponse user = userService.getCurrentUser(userId);
        return ResponseEntity.ok(user);
    }
    
    @PutMapping("/me")
    public ResponseEntity<UserResponse> updateCurrentUser(
            @CurrentUser String userId,
            @Valid @RequestBody UpdateUserRequest request) {
        UserResponse user = userService.updateCurrentUser(userId, request);
        return ResponseEntity.ok(user);
    }
    
    @PutMapping("/me/password")
    public ResponseEntity<ApiResponse> changePassword(
            @CurrentUser String userId,
            @Valid @RequestBody ChangePasswordRequest request) {
        userService.changePassword(userId, request);
        return ResponseEntity.ok(ApiResponse.success("Password changed successfully"));
    }
    
    @PostMapping("/me/avatar")
    public ResponseEntity<ApiResponse> uploadAvatar(
            @CurrentUser String userId,
            @RequestParam("file") MultipartFile file) {
        // TODO: Implement file upload logic
        String profilePictureUrl = "https://via.placeholder.com/150";
        userService.updateProfilePicture(userId, profilePictureUrl);
        return ResponseEntity.ok(ApiResponse.success("Avatar uploaded successfully", profilePictureUrl));
    }
    
    @DeleteMapping("/me/avatar")
    public ResponseEntity<ApiResponse> removeAvatar(@CurrentUser String userId) {
        userService.removeProfilePicture(userId);
        return ResponseEntity.ok(ApiResponse.success("Avatar removed successfully"));
    }
    
    @DeleteMapping("/me")
    public ResponseEntity<ApiResponse> deleteAccount(@CurrentUser String userId) {
        userService.deleteAccount(userId);
        return ResponseEntity.ok(ApiResponse.success("Account deleted successfully"));
    }
}
