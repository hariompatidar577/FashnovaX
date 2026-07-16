package com.FashnovaX.application.service;

import com.FashnovaX.application.dto.CartRequest;
import com.FashnovaX.application.entity.CartItem;
import com.FashnovaX.application.entity.Product;
import com.FashnovaX.application.entity.User;
import com.FashnovaX.application.repository.CartItemRepository;
import com.FashnovaX.application.repository.ProductRepository;
import com.FashnovaX.application.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    public CartItem addToCart(CartRequest request) {

        // product and user dono ko database se nikalo he ya nhi
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        //chaek krenge agr pehe se cart me he ya nhi

        Optional< CartItem> existingCartItem = cartItemRepository.findByUser_UserIdAndProduct_ProductId(user.getUserId(), product.getProductId());

        //agr exist krta he to
        if (existingCartItem.isPresent()){
            System.out.println("item exist quantity increase");
            //agr hua to sirf quantity increase kr do
            CartItem cartItem = existingCartItem.get();
            // jo quantity pehle se he usme jitmi or request aayi he vo bhi add kr di
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
            return  cartItemRepository.save(cartItem);
        }
        else {
// or agr new item he jo pehle se cart me nhi he to new row bnao
            System.out.println("new item added");

            CartItem newCartItem = new CartItem();
            newCartItem.setUser(user);
            newCartItem.setProduct(product);
            newCartItem.setQuantity(request.getQuantity());
            return cartItemRepository.save(newCartItem);
        }

    }
}
