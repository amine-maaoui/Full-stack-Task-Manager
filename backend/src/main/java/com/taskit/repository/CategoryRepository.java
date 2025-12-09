package com.taskit.repository;

import com.taskit.entity.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends MongoRepository<Category, String> {
    List<Category> findByUserId(String userId);
    Optional<Category> findByIdAndUserId(String id, String userId);
    Boolean existsByUserIdAndName(String userId, String name);
}

