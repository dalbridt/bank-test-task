package com.example.bankcards.entity;


import com.example.bankcards.entity.enums.CardStatus;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "cards")
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cardNumber;
    private String maskedNumber;
    private Double balance;

    @Enumerated(EnumType.STRING)
    private CardStatus status;
    private LocalDateTime expirationDate;

    @ManyToOne(fetch = FetchType.LAZY) // Многие карты → один пользователь
     @JoinColumn(name = "owner_id")    // имя колонки в базе
    private User owner;

    @CreationTimestamp
   @Column( updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
//    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
