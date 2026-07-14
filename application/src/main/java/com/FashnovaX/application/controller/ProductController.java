package com.FashnovaX.application.controller;

import com.FashnovaX.application.entity.Product;
import com.FashnovaX.application.repository.ProductRepository;
import com.FashnovaX.application.service.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
  private ProductServices productServices;

    // new product add krne ke liye url me category Id deni hogi
    @PostMapping("/add/{categoryId}")
    public ResponseEntity<?> addProducts(@PathVariable Long categoryId , @RequestBody Product product) {
        try {
            Product saveProduct = productServices.addProduct(categoryId, product);
            return new ResponseEntity<>(saveProduct, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllProducts() {
        return new ResponseEntity<>(productServices.getAllProducts(), HttpStatus.OK);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<?> getProductsByCategoryId(@PathVariable Long categoryId) {
        return new ResponseEntity<>(productServices.getProductsByCategoryId(categoryId), HttpStatus.OK);
    }
}
