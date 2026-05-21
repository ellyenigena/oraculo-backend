package com.oraculo.shared;

/**
 * Status de uma sessão de leitura.
 */
public enum SessionStatus {
    ACTIVE("Ativa"),
    COMPLETED("Concluída"),
    PAUSED("Pausada");

    private final String label;

    SessionStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
