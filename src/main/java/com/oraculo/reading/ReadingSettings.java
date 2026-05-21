package com.oraculo.reading;

import jakarta.persistence.Embeddable;
import lombok.*;

/**
 * Configurações de uma sessão de leitura.
 *
 * Usado como @Embeddable para ficar dentro de ReadingSession
 * sem precisar de tabela separada na V1.
 *
 * Evita dezenas de parâmetros soltos na sessão.
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingSettings {

    /**
     * Permite sortear a mesma carta mais de uma vez na sessão?
     */
    @Builder.Default
    private boolean allowRepeats = false;

    /**
     * Incluir cartas invertidas (reversed) no sorteio?
     * Para uso em camadas futuras.
     */
    @Builder.Default
    private boolean useReversedCards = false;

    /**
     * Mostrar a carta do fundo do baralho?
     */
    @Builder.Default
    private boolean showDeckBottom = false;

    /**
     * Sessão pode continuar após a tiragem inicial?
     */
    @Builder.Default
    private boolean continueSession = true;
}
