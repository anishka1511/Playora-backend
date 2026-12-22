package com.playora.backend.entity;

import jakarta.persistence.*;
import org.springframework.context.annotation.Configuration;

@Entity
@Table(name = "sports")
public class Sport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;


    @Column(name="name", nullable = false, unique = true)
    private String name;


    public Sport(){

    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
