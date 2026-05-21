package com.oraculo.card;

import com.oraculo.deck.Deck;
import com.oraculo.deck.DeckService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service de Card.
 * Responsável por toda a lógica de cadastro e consulta de cartas.
 */
@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;
    private final DeckService deckService;

    /**
     * Lista todas as cartas de um deck.
     */
    public List<Card> listarPorDeck(Long deckId) {
        deckService.buscarPorId(deckId); // valida se o deck existe
        return cardRepository.findByDeckId(deckId);
    }

    /**
     * Busca uma carta pelo ID.
     */
    public Card buscarPorId(Long id) {
        return cardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carta não encontrada com id: " + id));
    }

    /**
     * Salva uma carta associada a um deck.
     *
     * @param deckId ID do deck ao qual a carta pertence
     * @param card   dados da carta
     */
    public Card salvar(Long deckId, Card card) {
        Deck deck = deckService.buscarPorId(deckId);
        card.setDeck(deck);
        return cardRepository.save(card);
    }

    /**
     * Remove uma carta.
     */
    public void deletar(Long id) {
        buscarPorId(id);
        cardRepository.deleteById(id);
    }
}
