package com.taskit.repository;

import com.taskit.entity.Task;
import com.taskit.entity.enums.Priority;
import com.taskit.entity.enums.Status;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByOwnerId(String ownerId);
    List<Task> findByOwnerIdAndStatus(String ownerId, Status status);
    List<Task> findByOwnerIdAndPriority(String ownerId, Priority priority);
    List<Task> findByOwnerIdAndCategory(String ownerId, String category);
    Optional<Task> findByIdAndOwnerId(String id, String ownerId);
    List<Task> findByOwnerIdAndTitleContainingIgnoreCase(String ownerId, String title);
    long countByOwnerId(String ownerId);
    long countByOwnerIdAndStatus(String ownerId, Status status);
    long countByOwnerIdAndPriority(String ownerId, Priority priority);
}

