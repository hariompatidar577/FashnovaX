package com.FashnovaX.application.repository;

import com.FashnovaX.application.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order , Long> {

    //user ke sare order/bills dekhne ke liye
    List<Order> findByUser_UserId(Long userId);
}
