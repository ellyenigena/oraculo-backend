package com.oraculo.reading.dto;

import lombok.*;

/**
 * DTO de requisição para sortear cartas.
 *
 * Para tiragem ESTRUTURADA:
 *   { "deckId": 1, "spreadId": 1 }
 *
 * Para tiragem LIVRE:
 *   { "deckId": 1, "drawCount": 5 }
 *
 * Para CONTINUAR sessão:
 *   { "deckId": 1, "sessionId": 10, "drawCount": 2 }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DrawRequestDTO {

    /** ID do deck a ser usado */
    private Long deckId;

    /** ID da tiragem estruturada (opcional) */
    private Long spreadId;

    /** Quantidade de cartas livres (opcional) */
    private Integer drawCount;

    /** ID da sessão para continuar (opcional) */
    private Long sessionId;

    /** Configurações da sessão */
    private ReadingSettingsDTO settings;
}
