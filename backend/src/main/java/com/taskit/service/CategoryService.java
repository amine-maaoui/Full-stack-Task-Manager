package com.taskit.service;

import com.taskit.dto.request.CategoryRequest;
import com.taskit.dto.response.CategoryResponse;
import com.taskit.entity.Category;
import com.taskit.exception.BadRequestException;
import com.taskit.exception.ResourceNotFoundException;
import com.taskit.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {
    
    private final CategoryRepository categoryRepository;
    
    public List<CategoryResponse> getAllCategories(String userId) {
        return categoryRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request, String userId) {
        if (categoryRepository.existsByUserIdAndName(userId, request.getName())) {
            throw new BadRequestException("Category with this name already exists");
        }
        
        Category category = new Category(request.getName(), userId);
        Category savedCategory = categoryRepository.save(category);
        return mapToResponse(savedCategory);
    }
    
    @Transactional
    public CategoryResponse updateCategory(String id, CategoryRequest request, String userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        
        if (!category.getName().equals(request.getName()) && 
            categoryRepository.existsByUserIdAndName(userId, request.getName())) {
            throw new BadRequestException("Category with this name already exists");
        }
        
        category.setName(request.getName());
        Category updatedCategory = categoryRepository.save(category);
        return mapToResponse(updatedCategory);
    }
    
    @Transactional
    public void deleteCategory(String id, String userId) {
        Category category = categoryRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }
    
    private CategoryResponse mapToResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .userId(category.getUserId())
                .createdAt(category.getCreatedAt())
                .build();
    }
}
