package com.ibm.springdemo.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "INGREDIENT")
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Ingredient {
    @Id
    @Column(name = "INGREDIENT_ID")
    private String id;

    @Column(name = "INGREDIENT_NAME")
    private String name;

    @Column(name = "EXPIRATION_DATE")
    private LocalDate expiration;

    @ManyToMany
    @JoinTable(name = "INGREDIENT_ITEM", joinColumns = @JoinColumn(name = "INGREDIENT_ID"), inverseJoinColumns = @JoinColumn(name = "ITEM_ID"))
    private List<Item> items;
}
