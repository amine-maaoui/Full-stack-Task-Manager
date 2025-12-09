package com.taskit.service;

import com.taskit.dto.response.UserResponse;
import com.taskit.entity.UserSettings;
import com.taskit.exception.ResourceNotFoundException;
import com.taskit.repository.UserSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserSettingsService {
    
    private final UserSettingsRepository userSettingsRepository;
    
    public UserSettings getUserSettings(String userId) {
        return userSettingsRepository.findByUserId(userId)
                .orElseGet(() -> {
                    UserSettings defaultSettings = new UserSettings(userId);
                    return userSettingsRepository.save(defaultSettings);
                });
    }
    
    @Transactional
    public UserSettings updateUserSettings(String userId, UserSettings settings) {
        UserSettings existingSettings = userSettingsRepository.findByUserId(userId)
                .orElseGet(() -> new UserSettings(userId));
        
        if (settings.getEmailNotifications() != null) {
            existingSettings.setEmailNotifications(settings.getEmailNotifications());
        }
        if (settings.getPushNotifications() != null) {
            existingSettings.setPushNotifications(settings.getPushNotifications());
        }
        if (settings.getTaskReminders() != null) {
            existingSettings.setTaskReminders(settings.getTaskReminders());
        }
        if (settings.getDailyDigest() != null) {
            existingSettings.setDailyDigest(settings.getDailyDigest());
        }
        if (settings.getWeeklySummary() != null) {
            existingSettings.setWeeklySummary(settings.getWeeklySummary());
        }
        if (settings.getNotificationSound() != null) {
            existingSettings.setNotificationSound(settings.getNotificationSound());
        }
        if (settings.getDoNotDisturb() != null) {
            existingSettings.setDoNotDisturb(settings.getDoNotDisturb());
        }
        if (settings.getTheme() != null) {
            existingSettings.setTheme(settings.getTheme());
        }
        if (settings.getFontSize() != null) {
            existingSettings.setFontSize(settings.getFontSize());
        }
        if (settings.getViewMode() != null) {
            existingSettings.setViewMode(settings.getViewMode());
        }
        if (settings.getTaskLayout() != null) {
            existingSettings.setTaskLayout(settings.getTaskLayout());
        }
        if (settings.getSidebarPosition() != null) {
            existingSettings.setSidebarPosition(settings.getSidebarPosition());
        }
        if (settings.getProfileVisibility() != null) {
            existingSettings.setProfileVisibility(settings.getProfileVisibility());
        }
        if (settings.getDefaultTaskSharing() != null) {
            existingSettings.setDefaultTaskSharing(settings.getDefaultTaskSharing());
        }
        if (settings.getDefaultTaskPriority() != null) {
            existingSettings.setDefaultTaskPriority(settings.getDefaultTaskPriority());
        }
        if (settings.getDefaultTaskCategory() != null) {
            existingSettings.setDefaultTaskCategory(settings.getDefaultTaskCategory());
        }
        if (settings.getAutoArchiveCompletedTasks() != null) {
            existingSettings.setAutoArchiveCompletedTasks(settings.getAutoArchiveCompletedTasks());
        }
        if (settings.getAutoArchiveDays() != null) {
            existingSettings.setAutoArchiveDays(settings.getAutoArchiveDays());
        }
        if (settings.getWorkingHours() != null) {
            existingSettings.setWorkingHours(settings.getWorkingHours());
        }
        if (settings.getBreakReminders() != null) {
            existingSettings.setBreakReminders(settings.getBreakReminders());
        }
        if (settings.getFocusMode() != null) {
            existingSettings.setFocusMode(settings.getFocusMode());
        }
        
        return userSettingsRepository.save(existingSettings);
    }
}
