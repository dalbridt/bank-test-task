package com.example.bankcards.dto;

import com.example.bankcards.entity.enums.CardStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CardDto {
    private Long id;
    private String maskedNumber;
    private Double balance;
    private CardStatus status;
    private LocalDateTime expirationDate;
    private Long ownerId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
