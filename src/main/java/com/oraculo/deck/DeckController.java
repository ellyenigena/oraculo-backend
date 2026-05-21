package com.oraculo.deck;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller do Deck.
 *
 * Responsabilidade: apenas receber a requisição e devolver resposta.
 * NÃO contém lógica de negócio — tudo fica no DeckService.
 */
@RestController
@RequestMapping("/decks")
@RequiredArgsConstructor
public class DeckController {

    private final DeckService deckService;

    /**
     * GET /decks
     * Lista todos os baralhos.
     */
    @GetMapping
    public ResponseEntity<List<Deck>> listarTodos() {
        return ResponseEntity.ok(deckService.listarTodos());
    }

    /**
     * GET /decks/{id}
     * Busca um baralho específico.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Deck> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(deckService.buscarPorId(id));
    }

    /**
     * POST /decks
     * Cadastra um novo baralho.
     */
    @PostMapping
    public ResponseEntity<Deck> criar(@Valid @RequestBody Deck deck) {
        return ResponseEntity.status(HttpStatus.CREATED).body(deckService.salvar(deck));
    }

    /**
     * DELETE /decks/{id}
     * Remove um baralho.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        deckService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
