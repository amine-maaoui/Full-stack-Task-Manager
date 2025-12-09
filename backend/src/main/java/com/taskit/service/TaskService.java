package com.taskit.service;

import com.taskit.dto.request.TaskRequest;
import com.taskit.dto.response.TaskResponse;
import com.taskit.dto.response.TaskStatisticsResponse;
import com.taskit.entity.Task;
import com.taskit.entity.enums.Priority;
import com.taskit.entity.enums.Status;
import com.taskit.exception.ResourceNotFoundException;
import com.taskit.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {
    
    private final TaskRepository taskRepository;
    
    public List<TaskResponse> getAllTasks(String userId, Status status, Priority priority, String category, String search) {
        List<Task> tasks;
        
        if (status != null) {
            tasks = taskRepository.findByOwnerIdAndStatus(userId, status);
        } else if (priority != null) {
            tasks = taskRepository.findByOwnerIdAndPriority(userId, priority);
        } else if (category != null) {
            tasks = taskRepository.findByOwnerIdAndCategory(userId, category);
        } else if (search != null && !search.isEmpty()) {
            tasks = taskRepository.findByOwnerIdAndTitleContainingIgnoreCase(userId, search);
        } else {
            tasks = taskRepository.findByOwnerId(userId);
        }
        
        return tasks.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public TaskResponse getTaskById(String id, String userId) {
        Task task = taskRepository.findByIdAndOwnerId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        return mapToResponse(task);
    }
    
    @Transactional
    public TaskResponse createTask(TaskRequest request, String userId) {
        Task task = new Task(
                request.getTitle(),
                request.getDescription(),
                request.getPriority() != null ? request.getPriority() : Priority.MEDIUM,
                request.getCategory(),
                request.getDueDate(),
                request.getEstimatedTime(),
                userId
        );
        
        if (request.getTags() != null) {
            task.setTags(request.getTags());
        }
        
        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);
    }
    
    @Transactional
    public TaskResponse updateTask(String id, TaskRequest request, String userId) {
        Task task = taskRepository.findByIdAndOwnerId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        
        if (request.getTitle() != null) {
            task.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            task.setDescription(request.getDescription());
        }
        if (request.getPriority() != null) {
            task.setPriority(request.getPriority());
        }
        if (request.getCategory() != null) {
            task.setCategory(request.getCategory());
        }
        if (request.getDueDate() != null) {
            task.setDueDate(request.getDueDate());
        }
        if (request.getEstimatedTime() != null) {
            task.setEstimatedTime(request.getEstimatedTime());
        }
        if (request.getTags() != null) {
            task.setTags(request.getTags());
        }
        
        task.setUpdatedAt(new Date());
        Task updatedTask = taskRepository.save(task);
        return mapToResponse(updatedTask);
    }
    
    @Transactional
    public TaskResponse updateTaskStatus(String id, Status status, String userId) {
        Task task = taskRepository.findByIdAndOwnerId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        
        task.setStatus(status);
        task.setCompleted(status == Status.COMPLETED);
        task.setUpdatedAt(new Date());
        Task updatedTask = taskRepository.save(task);
        return mapToResponse(updatedTask);
    }
    
    @Transactional
    public TaskResponse completeTask(String id, String userId) {
        Task task = taskRepository.findByIdAndOwnerId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        
        task.setStatus(Status.COMPLETED);
        task.setCompleted(true);
        task.setUpdatedAt(new Date());
        Task updatedTask = taskRepository.save(task);
        return mapToResponse(updatedTask);
    }
    
    @Transactional
    public void deleteTask(String id, String userId) {
        Task task = taskRepository.findByIdAndOwnerId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        taskRepository.delete(task);
    }
    
    public TaskStatisticsResponse getTaskStatistics(String userId) {
        long totalTasks = taskRepository.countByOwnerId(userId);
        long completedTasks = taskRepository.countByOwnerIdAndStatus(userId, Status.COMPLETED);
        long pendingTasks = taskRepository.countByOwnerIdAndStatus(userId, Status.TODO);
        long inProgressTasks = taskRepository.countByOwnerIdAndStatus(userId, Status.IN_PROGRESS);
        long lowPriorityTasks = taskRepository.countByOwnerIdAndPriority(userId, Priority.LOW);
        long mediumPriorityTasks = taskRepository.countByOwnerIdAndPriority(userId, Priority.MEDIUM);
        long highPriorityTasks = taskRepository.countByOwnerIdAndPriority(userId, Priority.HIGH);
        long urgentPriorityTasks = taskRepository.countByOwnerIdAndPriority(userId, Priority.URGENT);
        
        return new TaskStatisticsResponse(
                totalTasks,
                completedTasks,
                pendingTasks,
                inProgressTasks,
                lowPriorityTasks,
                mediumPriorityTasks,
                highPriorityTasks,
                urgentPriorityTasks
        );
    }
    
    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .priority(task.getPriority())
                .category(task.getCategory())
                .dueDate(task.getDueDate())
                .estimatedTime(task.getEstimatedTime())
                .status(task.getStatus())
                .tags(task.getTags())
                .ownerId(task.getOwnerId())
                .completed(task.getCompleted())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
    
    public List<TaskResponse> getAllTasksForAdmin() {
        return taskRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteTaskForAdmin(String id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found");
        }
        taskRepository.deleteById(id);
    }
}
