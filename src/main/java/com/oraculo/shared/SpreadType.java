package com.oraculo.shared;

/**
 * Tipos de tiragem disponíveis no sistema.
 * Usar enum evita strings mágicas e erros de digitação.
 */
public enum SpreadType {
    THREE_CARDS("3 Cartas"),
    CELTIC_CROSS("Cruz Celta"),
    HORSESHOE("Ferradura"),
    SIMPLE_CROSS("Cruz Simples"),
    FREE("Tiragem Livre");

    private final String label;

    SpreadType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
