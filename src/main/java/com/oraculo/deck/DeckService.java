package com.oraculo.deck;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service do Deck.
 *
 * Toda a lógica de negócio fica aqui.
 * O controller apenas recebe e delega.
 */
@Service
@RequiredArgsConstructor
public class DeckService {

    private final DeckRepository deckRepository;

    /**
     * Lista todos os decks cadastrados.
     */
    public List<Deck> listarTodos() {
        return deckRepository.findAll();
    }

    /**
     * Busca um deck pelo ID.
     * Lança exceção se não encontrar (tratado pelo GlobalExceptionHandler).
     */
    public Deck buscarPorId(Long id) {
        return deckRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deck não encontrado com id: " + id));
    }

    /**
     * Salva um novo deck.
     */
    public Deck salvar(Deck deck) {
        return deckRepository.save(deck);
    }

    /**
     * Remove um deck pelo ID.
     */
    public void deletar(Long id) {
        buscarPorId(id); // valida se existe
        deckRepository.deleteById(id);
    }
}
