package com.ibm.springdemo.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "ORDER")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @Column(name = "ORDER_ID")
    private String id;

    @Column(name = "TIME", nullable = false)
    private LocalDateTime time;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "MENU_ITEMS")
    private List<String> itemsID;

    @ManyToOne
    @JoinTable(name = "USER", joinColumns = @JoinColumn(name = "ORDER_ID"), inverseJoinColumns = @JoinColumn(name = "USER_ID"))
    private User user;

}
