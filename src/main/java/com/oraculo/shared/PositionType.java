package com.oraculo.shared;

/**
 * Tipos de posição em uma tiragem.
 * Evita strings mágicas e centraliza as posições do sistema.
 */
public enum PositionType {
    PAST("Passado"),
    PRESENT("Presente"),
    FUTURE("Futuro"),
    SITUATION("Situação"),
    OBSTACLE("Obstáculo"),
    ADVICE("Conselho"),
    OUTCOME("Resultado"),
    GENERAL("Geral");

    private final String label;

    PositionType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
