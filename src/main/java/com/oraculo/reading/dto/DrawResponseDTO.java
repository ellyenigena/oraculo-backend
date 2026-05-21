package com.oraculo.reading.dto;

import lombok.*;

import java.util.List;

/**
 * DTO de resposta do sorteio.
 *
 * Exemplo de retorno:
 * {
 *   "sessionId": 1,
 *   "spread": "3 Cartas",
 *   "deck": "Baralho Cigano",
 *   "cards": [
 *     { "position": "Passado", "card": "Navio", "order": 1 },
 *     { "position": "Presente", "card": "Sol",   "order": 2 },
 *     { "position": "Futuro",   "card": "Trevo", "order": 3 }
 *   ],
 *   "deckBottom": "Lua"
 * }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DrawResponseDTO {

    private Long sessionId;
    private String spread;
    private String deck;
    private List<DrawnCardDTO> cards;

    /** Carta do fundo do baralho (se configurado) */
    private String deckBottom;

    /** Mensagem adicional (ex: "Sessão continuada") */
    private String message;
}
