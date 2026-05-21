package com.oraculo.reading;

import com.oraculo.card.Card;
import com.oraculo.core.ShuffleStrategy;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * ShuffleEngine — motor de embaralhamento.
 *
 * Implementa ShuffleStrategy com embaralhamento aleatório.
 *
 * Futuramente podem existir outras implementações:
 * - WeightedShuffleStrategy
 * - EnergyShuffle
 * - RitualShuffle
 *
 * Para trocar o algoritmo: basta criar nova classe que implemente ShuffleStrategy
 * e injetar no ReadingService. O resto do sistema NÃO muda.
 */
@Component
public class ShuffleEngine implements ShuffleStrategy {

    /**
     * Embaralha a lista de cartas de forma aleatória.
     * Não modifica a lista original — retorna uma nova lista.
     *
     * @param cards lista original de cartas do deck
     * @return nova lista embaralhada
     */
    @Override
    public List<Card> shuffle(List<Card> cards) {
        List<Card> embaralhadas = new ArrayList<>(cards);
        Collections.shuffle(embaralhadas);
        return embaralhadas;
    }

    /**
     * Sorteia N cartas sem repetição.
     *
     * @param cards     lista de cartas disponíveis
     * @param count     quantidade a sortear
     * @param allowRepeats se true, permite repetição
     * @return lista de cartas sorteadas
     */
    public List<Card> sortear(List<Card> cards, int count, boolean allowRepeats) {
        if (!allowRepeats && count > cards.size()) {
            throw new IllegalArgumentException(
                "Quantidade solicitada (" + count + ") é maior que o número de cartas disponíveis (" + cards.size() + ")"
            );
        }

        List<Card> embaralhadas = shuffle(cards);

        if (allowRepeats) {
            // Com repetição: sorteia N vezes com reposição
            List<Card> resultado = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                resultado.add(embaralhadas.get(i % embaralhadas.size()));
            }
            return resultado;
        } else {
            // Sem repetição: pega os N primeiros após embaralhar
            return embaralhadas.subList(0, count);
        }
    }

    /**
     * Retorna a última carta do baralho (fundo do deck).
     * Usada quando settings.showDeckBottom = true.
     *
     * @param cards lista embaralhada
     * @return última carta
     */
    public Card pegarFundoDoDeck(List<Card> cards) {
        if (cards == null || cards.isEmpty()) {
            throw new IllegalStateException("Deck vazio: não é possível pegar o fundo.");
        }
        List<Card> embaralhadas = shuffle(cards);
        return embaralhadas.get(embaralhadas.size() - 1);
    }
}
