package com.oraculo.deck;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório do Deck.
 * JpaRepository já fornece: save, findById, findAll, delete...
 */
@Repository
public interface DeckRepository extends JpaRepository<Deck, Long> {

    boolean existsByName(String name);
}
