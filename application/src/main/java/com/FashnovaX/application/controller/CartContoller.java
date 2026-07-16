package com.FashnovaX.application.controller;

import java.util.Optional;
import com.FashnovaX.application.dto.CartRequest;
import com.FashnovaX.application.entity.CartItem;
import com.FashnovaX.application.repository.CartItemRepository;
import com.FashnovaX.application.service.CartService;
import org.apache.catalina.LifecycleState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartContoller {

    @Autowired
    private CartService cartService;
    @Autowired
    private CartItemRepository cartItemRepository;


    // cart me new item dalne ke liye
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody CartRequest request) {

        try {
            CartItem savedItem = cartService.addToCart(request);
             return new ResponseEntity<>(savedItem , HttpStatus.CREATED);
        }
        catch (RuntimeException e){
            return  new ResponseEntity<>(e.getMessage() , HttpStatus.BAD_REQUEST);
        }
    }

    //sare cart items dekhne ke liye

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserCart( @PathVariable Long userId){
        List<CartItem> cartItems = cartItemRepository.findByUser_UserId(userId);
        return new ResponseEntity<>(cartItems, HttpStatus.OK);

    }

}