package com.oraculo.reading;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.oraculo.card.Card;
import com.oraculo.spread.SpreadPosition;
import jakarta.persistence.*;
import lombok.*;

/**
 * Entidade DrawnCard — carta sorteada em uma posição específica.
 *
 * Liga:
 * - A carta sorteada
 * - A posição em que ela caiu (ex: "Passado")
 * - A camada da leitura
 * - A ordem dentro dessa camada
 */
@Entity
@Table(name = "drawn_cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DrawnCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * A carta que foi sorteada.
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "card_id", nullable = false)
    private Card card;

    /**
     * A posição onde a carta caiu (pode ser null em tiragem livre).
     */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "position_id")
    private SpreadPosition position;

    /**
     * Camada de leitura à qual pertence.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "layer_id", nullable = false)
    @JsonIgnore
    private ReadingLayer layer;

    /**
     * Ordem de sorteio dentro da camada.
     */
    private Integer drawOrder;

    /**
     * Nome da posição (para tiragem livre, onde não há SpreadPosition).
     */
    private String positionLabel;
}
