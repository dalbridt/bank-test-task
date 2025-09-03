package com.example.bankcards.controller;

import com.example.bankcards.entity.Card;
import com.example.bankcards.service.CardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
public class CardController {
    // TODO надо заменить на дтошки
    private final CardService cardService;
    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping
    public Card createCard(@RequestBody Card card) {
        return cardService.createCard(card);
    }

    @GetMapping("/{id}")
    public Card getCardById(@PathVariable Long id) {
        return cardService.findCardById(id);
    }

    @GetMapping("/userId")
    public List<Card> getCardsByUserId(@RequestParam Long userId) {
        return cardService.findAllCardsForUser(userId);
    }

    @DeleteMapping
    public void deleteCardById(@RequestParam Long id) {
        cardService.deleteCardById(id);
    }
}
