package com.oraculo.reading;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade ReadingLayer — camada de leitura dentro de uma sessão.
 *
 * Na V1:
 * - MAIN: camada principal da tiragem
 *
 * Futuro:
 * - CLARIFICATION: camada explicativa (aprofundamento)
 * - CONTEXT: camada de contexto temático
 */
@Entity
@Table(name = "reading_layers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingLayer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Tipo da camada (MAIN, CLARIFICATION, etc.)
     */
    @Column(nullable = false)
    @Builder.Default
    private String type = "MAIN";

    /**
     * Sessão à qual essa camada pertence.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    @JsonIgnore
    private ReadingSession session;

    /**
     * Cartas sorteadas nessa camada.
     */
    @OneToMany(mappedBy = "layer", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @Builder.Default
    private List<DrawnCard> drawnCards = new ArrayList<>();
}
