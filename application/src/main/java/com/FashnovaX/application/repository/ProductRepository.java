package com.FashnovaX.application.repository;

import com.FashnovaX.application.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


    //kisi specific category ke sare product nikalne ke liye
    List<Product>findByCategory_CategoryId(Long categoryId);
}
