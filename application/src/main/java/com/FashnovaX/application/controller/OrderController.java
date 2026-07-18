package com.FashnovaX.application.controller;

import com.FashnovaX.application.entity.Order;
import com.FashnovaX.application.repository.OrderRepository;
import com.FashnovaX.application.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/orders")
public class OrderController {


    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderService orderService;

    //order place krne kr liye
    @PostMapping("/place/{userId}")
    public ResponseEntity<?> placeOrder( @PathVariable Long userId) {
        // Implementation for placing an order
        try
        {
            Order saveOrder = orderService.placeOrder(userId);
            return new ResponseEntity<>(saveOrder , HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage() ,HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserOrders(@PathVariable Long userId){

        List<Order> userOrders = orderRepository.findByUser_UserId(userId);

        if(userOrders.isEmpty()) { //ahr cart khali hua to
            return new ResponseEntity<>("No orders found for the specified user." , HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(userOrders , HttpStatus.OK);



    }
}
