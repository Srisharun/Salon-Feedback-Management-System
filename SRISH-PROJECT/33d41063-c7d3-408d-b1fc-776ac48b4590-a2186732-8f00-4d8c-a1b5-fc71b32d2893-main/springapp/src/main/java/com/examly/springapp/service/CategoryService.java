package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.examly.springapp.model.Category;

public interface CategoryService {

    List<Category> getAllCategories();

    Category createCategory(Category category);

    Category getCategoryById(int id);

    Category updateCategory(int id, Category category);

    boolean deleteCategory(int id);

    Page<Category> getCategoriesWithPagination(PageRequest pageable);
}

