package com.oraculo.card;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

    @Query("SELECT c FROM Card c WHERE c.deck.id = :deckId")
    List<Card> findByDeckId(Long deckId);

    @Query("SELECT COUNT(c) FROM Card c WHERE c.deck.id = :deckId")
    long countByDeckId(Long deckId);
}