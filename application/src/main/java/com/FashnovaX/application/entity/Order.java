package com.FashnovaX.application.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders") //order my sql me ek reserve name hota he to orders rkha
public class Order {

    //kis user ka order he

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id" )
    private Long orderId;

    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;

    //total bill kitna hua
    @Column(name = "total_amount" , nullable = false)
    private Double totalAmount;

    //order pending he ya delivered he ya cancel ho gya
    @Column(name = "order_status", nullable = false)
    private String orderStatus ="PENDING";

    //time of order
    @CreationTimestamp
    @Column(name = "order_date" , updatable = false)
    private LocalDateTime orderDate;

}
