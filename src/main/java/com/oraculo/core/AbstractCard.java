package com.oraculo.core;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Classe abstrata base para todos os tipos de carta.
 * Futuramente: TarotCard, LenormandCard, RunaCard
 * podem estender essa classe e compartilhar atributos comuns.
 *
 * Na V1, apenas Card é usada (herda desta).
 */
@Getter
@Setter
@MappedSuperclass
public abstract class AbstractCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @Column(nullable = false)
    protected String name;

    @Column(columnDefinition = "TEXT")
    protected String description;

    protected String imageUrl;
}
