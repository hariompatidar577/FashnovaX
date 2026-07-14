package com.FashnovaX.application.service;


import com.FashnovaX.application.entity.Category;
import com.FashnovaX.application.entity.Product;
import com.FashnovaX.application.repository.CategoryRepository;
import com.FashnovaX.application.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServices {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    //new product add krenge
    public Product addProduct(Long categoryId , Product product) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        //product ko category se link kiya
        product.setCategory(category);

        //and save kr liya database me
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }


    public List<Product>getProductsByCategoryId(Long categoryId) {
        return productRepository.findByCategory_CategoryId(categoryId);
    }
}
