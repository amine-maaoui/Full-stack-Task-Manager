package com.taskit.entity;

import com.taskit.entity.enums.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "user_settings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserSettings {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String userId;
    
    // Notification Settings
    private Boolean emailNotifications;
    private Boolean pushNotifications;
    private Boolean taskReminders;
    private Boolean dailyDigest;
    private Boolean weeklySummary;
    private String notificationSound;
    private Boolean doNotDisturb;
    
    // Display Settings
    private Theme theme;
    private FontSize fontSize;
    private ViewMode viewMode;
    private TaskLayout taskLayout;
    private SidebarPosition sidebarPosition;
    
    // Privacy Settings
    private ProfileVisibility profileVisibility;
    private TaskSharing defaultTaskSharing;
    
    // Productivity Settings
    private Priority defaultTaskPriority;
    private String defaultTaskCategory;
    private Boolean autoArchiveCompletedTasks;
    private Integer autoArchiveDays;
    private Boolean workingHours;
    private Boolean breakReminders;
    private Boolean focusMode;
    
    public UserSettings(String userId) {
        this.userId = userId;
        // Notification defaults
        this.emailNotifications = true;
        this.pushNotifications = true;
        this.taskReminders = true;
        this.dailyDigest = false;
        this.weeklySummary = false;
        this.notificationSound = "Default";
        this.doNotDisturb = false;
        
        // Display defaults
        this.theme = Theme.DARK;
        this.fontSize = FontSize.MEDIUM;
        this.viewMode = ViewMode.COMPACT;
        this.taskLayout = TaskLayout.LIST;
        this.sidebarPosition = SidebarPosition.LEFT;
        
        // Privacy defaults
        this.profileVisibility = ProfileVisibility.PRIVATE;
        this.defaultTaskSharing = TaskSharing.PRIVATE;
        
        // Productivity defaults
        this.defaultTaskPriority = Priority.MEDIUM;
        this.defaultTaskCategory = "General";
        this.autoArchiveCompletedTasks = false;
        this.autoArchiveDays = 30;
        this.workingHours = false;
        this.breakReminders = false;
        this.focusMode = false;
    }
}

