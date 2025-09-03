package com.example.bankcards.entity.enums;

import lombok.Getter;

@Getter
public enum CardStatus {
    ACTIVE("ACTIVE"),
    BLOCKED("BLOCKED"),
    EXPIRED("EXPIRED");
    private final String value;

    CardStatus(String value) {
        this.value = value;
    }
    public static CardStatus fromValue(String value) {
        for (CardStatus status : CardStatus.values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown status: " + value);
    }

}
