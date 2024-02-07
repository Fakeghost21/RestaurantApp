package com.ibm.springdemo.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PUBLISHER")
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Publisher {

    @Id
    @Column(name = "PUBLISHER_ID")
    private String id;

    @Column(name = "PUBLISHER_NAME")
    private String name;
}
