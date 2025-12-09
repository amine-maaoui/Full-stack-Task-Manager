package com.taskit.controller;

import com.taskit.dto.request.CategoryRequest;
import com.taskit.dto.response.ApiResponse;
import com.taskit.dto.response.CategoryResponse;
import com.taskit.security.CurrentUser;
import com.taskit.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class CategoryController {
    
    private final CategoryService categoryService;
    
    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategories(@CurrentUser String userId) {
        List<CategoryResponse> categories = categoryService.getAllCategories(userId);
        return ResponseEntity.ok(categories);
    }
    
    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(
            @CurrentUser String userId,
            @Valid @RequestBody CategoryRequest request) {
        CategoryResponse category = categoryService.createCategory(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponse> updateCategory(
            @PathVariable String id,
            @CurrentUser String userId,
            @Valid @RequestBody CategoryRequest request) {
        CategoryResponse category = categoryService.updateCategory(id, request, userId);
        return ResponseEntity.ok(category);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCategory(
            @PathVariable String id,
            @CurrentUser String userId) {
        categoryService.deleteCategory(id, userId);
        return ResponseEntity.ok(ApiResponse.success("Category deleted successfully"));
    }
}
