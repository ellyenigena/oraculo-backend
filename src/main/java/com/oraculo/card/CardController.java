package com.oraculo.card;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller de Card.
 *
 * As cartas são sempre acessadas dentro do contexto de um deck.
 * Ex: GET /decks/1/cards
 */
@RestController
@RequestMapping("/decks/{deckId}/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    /**
     * GET /decks/{deckId}/cards
     * Lista todas as cartas de um deck.
     */
    @GetMapping
    public ResponseEntity<List<Card>> listarPorDeck(@PathVariable Long deckId) {
        return ResponseEntity.ok(cardService.listarPorDeck(deckId));
    }

    /**
     * GET /decks/{deckId}/cards/{cardId}
     * Busca uma carta específica.
     */
    @GetMapping("/{cardId}")
    public ResponseEntity<Card> buscarPorId(@PathVariable Long deckId,
                                             @PathVariable Long cardId) {
        return ResponseEntity.ok(cardService.buscarPorId(cardId));
    }

    /**
     * POST /decks/{deckId}/cards
     * Cadastra uma nova carta no deck.
     */
    @PostMapping
    public ResponseEntity<Card> criar(@PathVariable Long deckId,
                                       @Valid @RequestBody Card card) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cardService.salvar(deckId, card));
    }

    /**
     * DELETE /decks/{deckId}/cards/{cardId}
     * Remove uma carta.
     */
    @DeleteMapping("/{cardId}")
    public ResponseEntity<Void> deletar(@PathVariable Long deckId,
                                         @PathVariable Long cardId) {
        cardService.deletar(cardId);
        return ResponseEntity.noContent().build();
    }
}
