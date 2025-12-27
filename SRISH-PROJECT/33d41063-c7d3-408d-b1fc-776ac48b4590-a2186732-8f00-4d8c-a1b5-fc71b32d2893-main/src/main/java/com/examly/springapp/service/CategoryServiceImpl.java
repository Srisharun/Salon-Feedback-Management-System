package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }
    
    @Override
    public Category createCategory(Category category) {
        return categoryRepo.save(category);
    }
    
    @Override
    public Category getCategoryById(int id) {
        Optional<Category> category = categoryRepo.findById(id);
        return category.orElse(null);
    }
    
    @Override
    public Category updateCategory(int id, Category category) {
        Optional<Category> existing = categoryRepo.findById(id);
        if (existing.isPresent()) {
            Category existingCategory = existing.get();
            existingCategory.setCategoryName(category.getCategoryName());
            return categoryRepo.save(existingCategory);
        }
        return null;
    }
    
    @Override
    public boolean deleteCategory(int id) {
        if (categoryRepo.existsById(id)) {
            categoryRepo.deleteById(id);
            return true;
        }
        return false;
    }
    
    @Override
    public Page<Category> getCategoriesWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return categoryRepo.findAll(pageable);
    }
}
