package com.examly.springapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public void run(String... args) throws Exception {
        // Initialize categories if they don't exist
        if (categoryRepo.count() == 0) {
            Category electricals = new Category();
            electricals.setCategoryName("Electricals");
            categoryRepo.save(electricals);
        }
    }
}