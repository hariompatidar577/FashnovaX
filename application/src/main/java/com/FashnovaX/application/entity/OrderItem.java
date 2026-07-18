package com.FashnovaX.application.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "order_items")
public class OrderItem {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_item_id")
    private Long orderItemId;


    //ye itemm kis bill ka ya order ka he he
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    //konsa product he
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    //kitni quantity he
    @Column(name = "quantity", nullable = false)
    private Integer quantity;


    //kharida tb price kya tha mtlb agr iska price pdta he to ye increase nhi hoga jo already orderd he
    @Column(nullable = false)
    private Double price;


}
