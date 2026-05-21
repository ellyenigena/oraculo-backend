package com.oraculo.reading.dto;

import lombok.*;

/**
 * DTO de uma carta sorteada na resposta.
 *
 * Exemplo:
 * {
 *   "position": "Passado",
 *   "card": "Navio",
 *   "cardDescription": "...",
 *   "order": 1
 * }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DrawnCardDTO {

    private String position;
    private String card;
    private String cardDescription;
    private String imageUrl;
    private Integer order;
}
