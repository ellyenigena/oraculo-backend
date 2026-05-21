package com.oraculo.reading;

import com.oraculo.deck.Deck;
import com.oraculo.shared.SessionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade ReadingSession — a mais importante do sistema.
 *
 * Representa uma LEITURA VIVA, não apenas uma tiragem isolada.
 *
 * Estrutura:
 *  ReadingSession
 *  ├── Deck
 *  ├── Settings
 *  ├── MainLayer
 *  ├── ClarificationLayers (futuro)
 *  ├── DeckBottom (futuro)
 *  └── Status
 *
 * Isso diferencia o sistema de apps comuns de cartomancia:
 * a sessão pode continuar, se aprofundar e guardar contexto.
 */
@Entity
@Table(name = "reading_sessions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Deck usado nessa sessão.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deck_id", nullable = false)
    private Deck deck;

    /**
     * Configurações da sessão (embutido na mesma tabela).
     */
    @Embedded
    @Builder.Default
    private ReadingSettings settings = new ReadingSettings();

    /**
     * Status atual da sessão.
     */
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private SessionStatus status = SessionStatus.ACTIVE;

    /**
     * Quando a sessão foi criada.
     */
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * Camadas de leitura (principal + clarificações futuras).
     */
    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<ReadingLayer> layers = new ArrayList<>();

    /**
     * Carta do fundo do baralho (a que ficou por último).
     * Será populada se settings.showDeckBottom = true.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "deck_bottom_card_id")
    private com.oraculo.card.Card deckBottomCard;
}
