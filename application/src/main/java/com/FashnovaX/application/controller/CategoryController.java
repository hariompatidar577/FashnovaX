package com.FashnovaX.application.controller;

import com.FashnovaX.application.entity.Category;
import com.FashnovaX.application.service.CategoryServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
   private CategoryServices categoryServices;

    @PostMapping("/add")
    public ResponseEntity<?> addcategory(@RequestBody Category category) {
try {
    Category savecategory = categoryServices.addcategory(category);
    return new ResponseEntity<>(savecategory, HttpStatus.CREATED);
}catch (RuntimeException e) {
    return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    }

}

@GetMapping("/all")
public ResponseEntity<?> getAllCategories() {
        return new ResponseEntity<>(categoryServices.getAllCategory(), HttpStatus.OK);


    }
}
