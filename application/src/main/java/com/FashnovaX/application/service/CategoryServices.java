package com.FashnovaX.application.service;

import com.FashnovaX.application.entity.Category;
import com.FashnovaX.application.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
public class CategoryServices {

    @Autowired
    private CategoryRepository categoryRepository;


    //category add ki
    public Category addcategory(Category category) {

        if (categoryRepository.findByName(category.getName()).isPresent()) {
            throw new RuntimeException("Category already exists");
        }
        return categoryRepository.save(category);
    }


    //sari category return kr denge
    public List<Category> getAllCategory(){
        return categoryRepository.findAll();
    }
}
