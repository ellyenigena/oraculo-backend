package com.oraculo.core;

import com.oraculo.card.Card;

import java.util.List;

/**
 * Interface para estratégia de embaralhamento.
 * Permite trocar o algoritmo de embaralhamento sem alterar o resto do sistema.
 *
 * Implementações atuais: RandomShuffle
 * Implementações futuras: WeightedShuffle, EnergyShuffle, RitualShuffle
 */
public interface ShuffleStrategy {

    /**
     * Recebe uma lista de cartas e retorna em ordem embaralhada.
     *
     * @param cards lista original de cartas do deck
     * @return lista embaralhada
     */
    List<Card> shuffle(List<Card> cards);
}
