package com.FashnovaX.application.repository;

import com.FashnovaX.application.entity.CartItem;
import com.FashnovaX.application.entity.Order;
import com.FashnovaX.application.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem , Long> {

//    void deleteAll(List<CartItem> cartItems);
}
