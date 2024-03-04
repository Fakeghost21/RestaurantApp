package com.ibm.springdemo.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ORDERS")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Orders {

    @Id
    @Column(name = "ORDER_ID")
    private String id;

    @Column(name = "TIME", nullable = false)
    private LocalDateTime time;

    @Column(name = "STATUS")
    private String status;

    @ManyToMany
    @JoinTable(name = "ORDER_ITEMS", joinColumns = @JoinColumn(name = "ORDER_ID"), inverseJoinColumns = @JoinColumn(name = "ITEM_ID"))
    private List<Item> itemsID;

    @ManyToOne
    @JoinColumn(name = "USER_ID")
    private Users users;
}
