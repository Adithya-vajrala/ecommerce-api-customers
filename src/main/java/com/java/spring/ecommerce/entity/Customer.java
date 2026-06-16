package com.java.spring.ecommerce.entity;

import com.java.spring.ecommerce.enums.Gender;
import com.java.spring.ecommerce.enums.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name ="customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private String phone;
    private String password;
    @Enumerated(EnumType.STRING)
    private Gender gender;
    @Enumerated(EnumType.STRING)
    private Status status; //Backend operation
    private LocalDateTime createdAt;
    private LocalDateTime lastLoggedInAt;
}
