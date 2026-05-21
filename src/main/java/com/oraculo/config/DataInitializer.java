package com.oraculo.config;

import com.oraculo.card.Card;
import com.oraculo.card.CardRepository;
import com.oraculo.deck.Deck;
import com.oraculo.deck.DeckRepository;
import com.oraculo.shared.PositionType;
import com.oraculo.shared.SpreadType;
import com.oraculo.spread.Spread;
import com.oraculo.spread.SpreadPosition;
import com.oraculo.spread.SpreadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Popula o banco H2 com dados de exemplo ao iniciar a aplicação.
 * Facilita testes sem precisar fazer POST manualmente.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final DeckRepository deckRepository;
    private final CardRepository cardRepository;
    private final SpreadRepository spreadRepository;

    @Override
    public void run(String... args) {
        log.info("=== Inicializando dados de exemplo ===");

        // ── DECK: Baralho Cigano ──────────────────────────────
        Deck cigano = deckRepository.save(Deck.builder()
                .name("Baralho Cigano")
                .description("Baralho Lenormand com 36 cartas. Origem cigana europeia.")
                .allowReversed(false)
                .build());

        List<String[]> cartasCigano = List.of(
            new String[]{"Cavaleiro",  "Mensagens e novidades chegando rapidamente."},
            new String[]{"Trevo",      "Boa sorte, pequenas alegrias e oportunidades."},
            new String[]{"Navio",      "Viagens, movimentos e mudanças de rumo."},
            new String[]{"Casa",       "Lar, família, segurança e estabilidade."},
            new String[]{"Árvore",     "Saúde, crescimento lento e raízes."},
            new String[]{"Nuvens",     "Confusão, dúvidas e situações nebulosas."},
            new String[]{"Serpente",   "Sabedoria, traição ou energia feminina intensa."},
            new String[]{"Caixão",     "Fim de ciclo, transformação e encerramento."},
            new String[]{"Buquê",      "Beleza, presentes, talentos e gratidão."},
            new String[]{"Foice",      "Colheita, decisões rápidas ou perigo."},
            new String[]{"Chicote",    "Conflitos, repetição e situações dolorosas."},
            new String[]{"Pássaros",   "Comunicação, conversas e ansiedade."},
            new String[]{"Criança",    "Início, inocência, novos projetos."},
            new String[]{"Raposa",     "Esperteza, estratégia ou engano."},
            new String[]{"Urso",       "Força, poder, liderança e finanças."},
            new String[]{"Estrelas",   "Esperança, sonhos, orientação espiritual."},
            new String[]{"Cegonha",    "Mudanças positivas, renovação."},
            new String[]{"Cachorro",   "Amizade, lealdade e confiança."},
            new String[]{"Torre",      "Isolamento, autoridade, solidão."},
            new String[]{"Jardim",     "Sociedade, eventos sociais, grupos."},
            new String[]{"Montanha",   "Obstáculos, atrasos e desafios."},
            new String[]{"Caminhos",   "Escolhas e decisões a tomar."},
            new String[]{"Ratos",      "Perdas, preocupações e escassez."},
            new String[]{"Coração",    "Amor, sentimentos e emoções profundas."},
            new String[]{"Anel",       "Comprometimento, contratos e alianças."},
            new String[]{"Livro",      "Segredos, conhecimento e estudos."},
            new String[]{"Carta",      "Documentos, notícias e mensagens."},
            new String[]{"Homem",      "Figura masculina ou o próprio consulente."},
            new String[]{"Mulher",     "Figura feminina ou a própria consulente."},
            new String[]{"Lírio",      "Paz, maturidade, pureza e virtude."},
            new String[]{"Sol",        "Sucesso, alegria, clareza e vitória."},
            new String[]{"Lua",        "Intuição, emoções e reconhecimento."},
            new String[]{"Chave",      "Soluções, revelações e abertura."},
            new String[]{"Peixe",      "Abundância, dinheiro e fluxo."},
            new String[]{"Âncora",     "Estabilidade, persistência e segurança."},
            new String[]{"Cruz",       "Destino, karma, fardo a carregar."}
        );

        cartasCigano.forEach(c ->
            cardRepository.save(Card.builder()
                .name(c[0])
                .description(c[1])
                .deck(cigano)
                .build())
        );

        // ── DECK: Tarot Rider-Waite (Arcanos Maiores) ─────────
        Deck tarot = deckRepository.save(Deck.builder()
                .name("Tarot Rider-Waite")
                .description("22 Arcanos Maiores do Tarot Rider-Waite.")
                .allowReversed(true)
                .build());

        List<String[]> cartasTarot = List.of(
            new String[]{"O Louco",        "Liberdade, início de jornada, espontaneidade."},
            new String[]{"O Mago",         "Manifestação, poder e habilidade."},
            new String[]{"A Sacerdotisa",  "Intuição, mistério e sabedoria interior."},
            new String[]{"A Imperatriz",   "Abundância, fertilidade e criatividade."},
            new String[]{"O Imperador",    "Autoridade, estrutura e liderança."},
            new String[]{"O Hierofante",   "Tradição, espiritualidade e ensinamentos."},
            new String[]{"Os Amantes",     "Amor, escolhas e relacionamentos."},
            new String[]{"O Carro",        "Determinação, vitória e controle."},
            new String[]{"A Força",        "Coragem, paciência e domínio interior."},
            new String[]{"O Eremita",      "Reflexão, solidão e busca espiritual."},
            new String[]{"A Roda da Fortuna", "Ciclos, destino e mudanças."},
            new String[]{"A Justiça",      "Equilíbrio, verdade e consequências."},
            new String[]{"O Enforcado",    "Espera, sacrifício e nova perspectiva."},
            new String[]{"A Morte",        "Transformação, fim de ciclo e renascimento."},
            new String[]{"A Temperança",   "Moderação, paciência e harmonia."},
            new String[]{"O Diabo",        "Apego, ilusão e sombras."},
            new String[]{"A Torre",        "Ruptura súbita e libertação."},
            new String[]{"A Estrela",      "Esperança, cura e inspiração."},
            new String[]{"A Lua",          "Ilusão, medo e inconsciente."},
            new String[]{"O Sol",          "Clareza, alegria e sucesso."},
            new String[]{"O Julgamento",   "Chamado, reavaliação e transformação."},
            new String[]{"O Mundo",        "Completude, realização e integração."}
        );

        cartasTarot.forEach(c ->
            cardRepository.save(Card.builder()
                .name(c[0])
                .description(c[1])
                .deck(tarot)
                .build())
        );

        // ── SPREADS ───────────────────────────────────────────

        // Tiragem de 3 Cartas
        Spread tresCartas = Spread.builder()
                .name("3 Cartas")
                .description("Passado, Presente e Futuro.")
                .type(SpreadType.THREE_CARDS)
                .structured(true)
                .build();

        tresCartas.setPositions(List.of(
            SpreadPosition.builder().name("Passado").positionOrder(1).positionType(PositionType.PAST).spread(tresCartas).build(),
            SpreadPosition.builder().name("Presente").positionOrder(2).positionType(PositionType.PRESENT).spread(tresCartas).build(),
            SpreadPosition.builder().name("Futuro").positionOrder(3).positionType(PositionType.FUTURE).spread(tresCartas).build()
        ));
        spreadRepository.save(tresCartas);

        // Cruz Simples
        Spread cruzSimples = Spread.builder()
                .name("Cruz Simples")
                .description("Situação, Obstáculo e Conselho.")
                .type(SpreadType.SIMPLE_CROSS)
                .structured(true)
                .build();

        cruzSimples.setPositions(List.of(
            SpreadPosition.builder().name("Situação").positionOrder(1).positionType(PositionType.SITUATION).spread(cruzSimples).build(),
            SpreadPosition.builder().name("Obstáculo").positionOrder(2).positionType(PositionType.OBSTACLE).spread(cruzSimples).build(),
            SpreadPosition.builder().name("Conselho").positionOrder(3).positionType(PositionType.ADVICE).spread(cruzSimples).build()
        ));
        spreadRepository.save(cruzSimples);

        // Tiragem Livre
        Spread livre = Spread.builder()
                .name("Tiragem Livre")
                .description("Quantidade de cartas definida pelo usuário.")
                .type(SpreadType.FREE)
                .structured(false)
                .build();
        spreadRepository.save(livre);

        log.info("=== Dados carregados com sucesso! ===");
        log.info("Decks: Baralho Cigano (36 cartas), Tarot Rider-Waite (22 cartas)");
        log.info("Spreads: 3 Cartas (id=1), Cruz Simples (id=2), Tiragem Livre (id=3)");
        log.info("Acesse: http://localhost:8080/h2-console");
    }
}
