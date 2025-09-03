package com.example.bankcards.service;

import com.example.bankcards.entity.Card;
import com.example.bankcards.repository.CardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Card createCard(Card card) {
        return cardRepository.save(card);
    }

    public Card findCardById(Long id) {
        return cardRepository.findById(id).orElse(null);
    }
    // получить все карты по Id владельца
    public List<Card> findAllCardsForUser(Long userId) {
        return cardRepository.findAllByOwnerId(userId);
    }

    public void deleteCardById(Long id) {
        cardRepository.deleteById(id);
    }
    // удалить карту

}
