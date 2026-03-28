package com.KM.FS.Entity;

import com.KM.FS.Entity.FoodSubCat;
import com.KM.FS.Enums.OrderStatus;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "order_items")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private Long quantity;
        private Double totalPrice;
        @Enumerated(EnumType.STRING)
        private OrderStatus status;
        @ManyToOne
        @JoinColumn(name = "order_id")
        @JsonBackReference
        private Orders order;
        @ManyToOne
        @JoinColumn(name = "food_id")
        private FoodSubCat foodSubCat;
}