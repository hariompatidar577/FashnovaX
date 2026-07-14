package com.FashnovaX.application.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cart_items")
public class CartItem {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "cart_item_id")
    private Long cartItemId;


    //kis user ka cart he [forein key]
    @ManyToOne
    @JoinColumn(name = "user_id" ,  nullable = false)
    private User user;


    //konsa kapdaa add kiya he [foreing key]
    @ManyToOne
    @JoinColumn(name = "product_id" ,  nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;


    @CreationTimestamp
    @Column(name = "added_at" , updatable = false)
    private LocalDateTime addedAt;

}
