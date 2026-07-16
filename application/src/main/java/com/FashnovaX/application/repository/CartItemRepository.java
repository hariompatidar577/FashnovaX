package com.FashnovaX.application.repository;

import com.FashnovaX.application.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem , Long> {

//cheak krna ki khya ye item pehle se cart me he ya nhi
    Optional<CartItem> findByUser_UserIdAndProduct_ProductId(@Param("userId") Long userId, @Param("productId") Long productId);

    //user ka pura cart dekhne ke liye  (cheackout page )
    List<CartItem> findByUser_UserId(@Param("userId")Long userId);
}
