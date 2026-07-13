package com.FashnovaX.application.controller;

import com.FashnovaX.application.repository.ProductRepository;
import com.FashnovaX.application.service.ProductServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @Autowired
  private ProductServices productServices;


}
