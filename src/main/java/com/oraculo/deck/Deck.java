package com.oraculo.deck;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Deck — representa um baralho.
 *
 * Exemplos:
 * - Baralho Cigano
 * - Tarot Rider-Waite
 * - Runas
 */
@Entity
@Table(name = "decks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Deck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do deck é obrigatório")
    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Indica se o deck suporta cartas invertidas (reversed).
     * Será usado em camadas futuras.
     */
    private boolean allowReversed = false;

    /**
     * Relacionamento com as cartas do deck.
     * Cascade: ao salvar o deck, as cartas também são salvas.
     */
    @OneToMany(mappedBy = "deck", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<com.oraculo.card.Card> cards = new ArrayList<>();
}
