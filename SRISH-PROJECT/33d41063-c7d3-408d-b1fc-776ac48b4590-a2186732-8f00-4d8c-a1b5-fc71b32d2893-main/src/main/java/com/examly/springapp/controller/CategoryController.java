package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // ✅ CREATE
    @PostMapping(value = "/categories", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Category> createCategory(
            @RequestBody(required = false) Category category) {

        if (category == null ||
            category.getCategoryName() == null ||
            category.getCategoryName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Category saved = categoryService.createCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // ✅ GET ALL
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {

        List<Category> categories = categoryService.getAllCategories();

        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }

        return ResponseEntity.ok(categories); // 200
    }

    // ✅ GET BY ID
    @GetMapping("/categories/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable int id) {

        Category category = categoryService.getCategoryById(id);

        if (category == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(category);
    }

    // ✅ UPDATE
    @PutMapping(value = "/categories/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Category> updateCategory(
            @PathVariable int id,
            @RequestBody(required = false) Category category) {

        if (category == null ||
            category.getCategoryName() == null ||
            category.getCategoryName().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Category updated = categoryService.updateCategory(id, category);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    // ✅ DELETE
    @DeleteMapping("/categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id) {

        boolean deleted = categoryService.deleteCategory(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok().build();
    }
    
    // ✅ PAGINATION
    @GetMapping("/categories/page/{page}/{size}")
    public ResponseEntity<Page<Category>> getCategoriesWithPagination(
            @PathVariable int page, 
            @PathVariable int size) {
        
        Page<Category> categories = categoryService.getCategoriesWithPagination(page, size);
        return ResponseEntity.ok(categories);
    }
}