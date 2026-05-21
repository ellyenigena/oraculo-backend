package com.oraculo.spread;

import com.oraculo.shared.SpreadType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade Spread — representa um tipo de tiragem.
 *
 * Exemplos:
 * - 3 Cartas (Passado, Presente, Futuro)
 * - Cruz Celta
 * - Ferradura
 * - Tiragem Livre
 */
@Entity
@Table(name = "spreads")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Spread {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da tiragem é obrigatório")
    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Tipo da tiragem (enum).
     * Evita strings mágicas no sistema.
     */
    @NotNull(message = "Tipo da tiragem é obrigatório")
    @Enumerated(EnumType.STRING)
    private SpreadType type;

    /**
     * Indica se a tiragem tem posições fixas.
     * true = 3 Cartas, Cruz Celta...
     * false = Tiragem Livre (quantidade variável)
     */
    private boolean structured = true;

    /**
     * Posições da tiragem (Passado, Presente, Futuro...).
     * Apenas para tiragens estruturadas.
     */
    @OneToMany(mappedBy = "spread", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("positionOrder ASC")
    @Builder.Default
    private List<SpreadPosition> positions = new ArrayList<>();
}
