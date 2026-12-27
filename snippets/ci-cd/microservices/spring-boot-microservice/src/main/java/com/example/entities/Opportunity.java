package com.example.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "opportunity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Opportunity {

    @Id
    @Column(length = 30)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(name = "stage_name")
    private String stageName;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(length = 1)
    private String multibancarise;

    private String email;
}