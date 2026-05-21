package com.oraculo.core;

import com.oraculo.reading.dto.DrawRequestDTO;
import com.oraculo.reading.dto.DrawResponseDTO;

/**
 * Interface para o motor de leitura.
 * Separa a regra de leitura do controller e do banco.
 *
 * Permite criar diferentes motores no futuro:
 * - SimpleReadingEngine (V1)
 * - SessionReadingEngine (V2)
 * - AiReadingEngine (V3)
 */
public interface ReadingEngine {

    /**
     * Realiza o sorteio de cartas.
     *
     * @param request dados da requisição (deckId, spreadId ou drawCount)
     * @return resultado com cartas sorteadas e suas posições
     */
    DrawResponseDTO draw(DrawRequestDTO request);
}
