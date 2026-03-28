package com.KM.FS.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "foodsubcat",uniqueConstraints = {@UniqueConstraint(columnNames = "foodName")})
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class FoodSubCat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String foodName;
    private String description;
    private Double price;
    private String imgUrl;
    private Boolean isAvailable;
    private String vegOrNonVeg;
    @ManyToOne
    @JoinColumn(name = "foodId")
    @JsonBackReference
    private Food food;
}

