package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import com.examly.springapp.model.Product;

public interface ProductService {
    List<Product> getAllProducts();
    Product saveProduct(Product product);
    Optional<Product> getProductById(Long id);
    Product updateProduct(Long id, Product product);
    List<Product> getProductsByCategoryName(String categoryName);
    List<Product> getProductsByName(String productName);
}
