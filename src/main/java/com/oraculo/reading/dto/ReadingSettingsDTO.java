package com.oraculo.reading.dto;

import lombok.*;

/**
 * DTO para configurações passadas na requisição de criação de sessão.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReadingSettingsDTO {

    private boolean allowRepeats = false;
    private boolean useReversedCards = false;
    private boolean showDeckBottom = false;
    private boolean continueSession = true;
}
