package com.oraculo.spread;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.oraculo.shared.PositionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * Entidade SpreadPosition — representa uma posição dentro de uma tiragem.
 *
 * Exemplos:
 * - Posição 1: Passado
 * - Posição 2: Presente
 * - Posição 3: Futuro
 */
@Entity
@Table(name = "spread_positions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpreadPosition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da posição é obrigatório")
    @Column(nullable = false)
    private String name;

    /**
     * Ordem da posição dentro da tiragem.
     * 1 = primeira carta, 2 = segunda...
     */
    @Column(name = "position_order", nullable = false)
    private Integer positionOrder;

    /**
     * Tipo semântico da posição (enum).
     * Facilitará interpretações futuras.
     */
    @Enumerated(EnumType.STRING)
    private PositionType positionType;

    /**
     * Tiragem à qual essa posição pertence.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spread_id", nullable = false)
    @JsonIgnore
    private Spread spread;
}
