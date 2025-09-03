package com.example.bankcards.entity;

import com.example.bankcards.entity.enums.UserRole;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    @CreationTimestamp
    @Column( updatable = false)
    private LocalDateTime createdAt;


}
