package com.FashnovaX.application.service;

import com.FashnovaX.application.entity.CartItem;
import com.FashnovaX.application.entity.Order;
import com.FashnovaX.application.entity.OrderItem;
import com.FashnovaX.application.entity.User;
import com.FashnovaX.application.repository.CartItemRepository;
import com.FashnovaX.application.repository.OrderItemRepository;
import com.FashnovaX.application.repository.OrderRepository;
import com.FashnovaX.application.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

@Autowired
private OrderRepository orderRepository;

@Autowired
private OrderItemRepository orderItemRepository;

@Autowired
private UserRepository userRepository;

@Autowired
private CartItemRepository cartItemRepository;


@Transactional
//  @Transactional annotation use kiya jata he kyu ki agr billing process aadha hua and sysstem off ho gya to uss
//  transaction ko pura cancel kr dega bich mee adhura nhi chodta ya  to pura krega ya kuch nhi
public Order placeOrder(Long userId) {

    //1. pehle user or cart nikalte he

    User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("user not found!.."));

    //ye pure cart ki list dega
    List<CartItem> cartItems = cartItemRepository.findByUser_UserId(userId);

//    agr cart khali hua to
    if (cartItems.isEmpty()) {
        throw new RuntimeException("Cart is empty!..");
    }

//    ab cart ke items ki price calculate kero sari
    double totalAmount = 0.0;
    for (CartItem item : cartItems) {
        totalAmount = totalAmount + item.getProduct().getPrice() * item.getQuantity();
    }

//    main bil banao or database me store kro

    Order order = new Order();
    order.setUser(user);
    order.setTotalAmount(totalAmount);
    order.setOrderStatus("PENDING");
    Order savedOrder = orderRepository.save(order); // total billing ho gai


    //ab cart ki ek ek item ko order items me add kro
    for (CartItem item : cartItems) {
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(savedOrder);
        orderItem.setProduct(item.getProduct());
        orderItem.setQuantity(item.getQuantity());
        orderItem.setPrice(item.getProduct().getPrice()); //yha price fix frezz kr diya he

        orderItemRepository.save(orderItem);

    }

    //ab cart khali krna he order ho gya he to
    cartItemRepository.deleteAll(cartItems);

    return savedOrder;
}
}




