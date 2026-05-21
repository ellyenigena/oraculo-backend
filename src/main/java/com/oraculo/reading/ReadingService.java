package com.oraculo.reading;

import com.oraculo.card.Card;
import com.oraculo.card.CardRepository;
import com.oraculo.core.ReadingEngine;
import com.oraculo.deck.Deck;
import com.oraculo.deck.DeckService;
import com.oraculo.reading.dto.*;
import com.oraculo.shared.SessionStatus;
import com.oraculo.spread.Spread;
import com.oraculo.spread.SpreadPosition;
import com.oraculo.spread.SpreadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * ReadingService — o cérebro da primeira etapa.
 *
 * Responsável por:
 * - Pegar o deck
 * - Embaralhar as cartas (via ShuffleEngine)
 * - Sortear cartas nas posições
 * - Organizar a sessão e camadas
 * - Retornar o resultado
 *
 * Fluxo:
 * Controller → ReadingService → ShuffleEngine → Repository
 */
@Service
@RequiredArgsConstructor
public class ReadingService implements ReadingEngine {

    private final DeckService deckService;
    private final SpreadService spreadService;
    private final CardRepository cardRepository;
    private final ReadingSessionRepository sessionRepository;
    private final ShuffleEngine shuffleEngine;

    /**
     * Ponto central de sorteio — implementa ReadingEngine.
     * Decide se é tiragem estruturada, livre ou continuação de sessão.
     */
    @Override
    @Transactional
    public DrawResponseDTO draw(DrawRequestDTO request) {
        // Continuação de sessão existente
        if (request.getSessionId() != null) {
            return continuarSessao(request);
        }

        // Tiragem estruturada (com spreadId)
        if (request.getSpreadId() != null) {
            return novoSorteioEstruturado(request);
        }

        // Tiragem livre (com drawCount)
        if (request.getDrawCount() != null && request.getDrawCount() > 0) {
            return novoSorteioLivre(request);
        }

        throw new IllegalArgumentException("Informe spreadId (tiragem estruturada) ou drawCount (tiragem livre).");
    }

    // ─────────────────────────────────────────────
    // TIRAGEM ESTRUTURADA
    // ─────────────────────────────────────────────

    private DrawResponseDTO novoSorteioEstruturado(DrawRequestDTO request) {
        Deck deck = deckService.buscarPorId(request.getDeckId());
        Spread spread = spreadService.buscarPorId(request.getSpreadId());
        List<Card> cartas = cardRepository.findByDeckId(deck.getId());

        if (cartas.isEmpty()) {
            throw new IllegalStateException("O deck '" + deck.getName() + "' não possui cartas cadastradas.");
        }

        ReadingSettings settings = buildSettings(request.getSettings());
        int quantidade = spread.getPositions().size();

        // Sorteia as cartas
        List<Card> sorteadas = shuffleEngine.sortear(cartas, quantidade, settings.isAllowRepeats());

        // Cria a sessão
        ReadingSession sessao = criarSessao(deck, settings);

        // Cria a camada principal e associa as cartas sorteadas
        ReadingLayer camadaPrincipal = criarCamada(sessao, "MAIN");
        List<SpreadPosition> posicoes = spread.getPositions();

        List<DrawnCardDTO> resultado = new ArrayList<>();
        for (int i = 0; i < sorteadas.size(); i++) {
            Card carta = sorteadas.get(i);
            SpreadPosition posicao = posicoes.get(i);

            DrawnCard drawnCard = DrawnCard.builder()
                    .card(carta)
                    .position(posicao)
                    .layer(camadaPrincipal)
                    .drawOrder(i + 1)
                    .positionLabel(posicao.getName())
                    .build();

            camadaPrincipal.getDrawnCards().add(drawnCard);

            resultado.add(DrawnCardDTO.builder()
                    .position(posicao.getName())
                    .card(carta.getName())
                    .cardDescription(carta.getDescription())
                    .imageUrl(carta.getImageUrl())
                    .order(i + 1)
                    .build());
        }

        sessao.getLayers().add(camadaPrincipal);

        // Fundo do deck
        String fundoDoDeck = null;
        if (settings.isShowDeckBottom()) {
            Card fundo = shuffleEngine.pegarFundoDoDeck(cartas);
            sessao.setDeckBottomCard(fundo);
            fundoDoDeck = fundo.getName();
        }

        sessionRepository.save(sessao);

        return DrawResponseDTO.builder()
                .sessionId(sessao.getId())
                .spread(spread.getName())
                .deck(deck.getName())
                .cards(resultado)
                .deckBottom(fundoDoDeck)
                .message("Tiragem estruturada realizada com sucesso.")
                .build();
    }

    // ─────────────────────────────────────────────
    // TIRAGEM LIVRE
    // ─────────────────────────────────────────────

    private DrawResponseDTO novoSorteioLivre(DrawRequestDTO request) {
        Deck deck = deckService.buscarPorId(request.getDeckId());
        List<Card> cartas = cardRepository.findByDeckId(deck.getId());

        if (cartas.isEmpty()) {
            throw new IllegalStateException("O deck '" + deck.getName() + "' não possui cartas cadastradas.");
        }

        ReadingSettings settings = buildSettings(request.getSettings());
        List<Card> sorteadas = shuffleEngine.sortear(cartas, request.getDrawCount(), settings.isAllowRepeats());

        ReadingSession sessao = criarSessao(deck, settings);
        ReadingLayer camadaPrincipal = criarCamada(sessao, "MAIN");

        List<DrawnCardDTO> resultado = new ArrayList<>();
        for (int i = 0; i < sorteadas.size(); i++) {
            Card carta = sorteadas.get(i);
            String label = "Carta " + (i + 1);

            DrawnCard drawnCard = DrawnCard.builder()
                    .card(carta)
                    .layer(camadaPrincipal)
                    .drawOrder(i + 1)
                    .positionLabel(label)
                    .build();

            camadaPrincipal.getDrawnCards().add(drawnCard);

            resultado.add(DrawnCardDTO.builder()
                    .position(label)
                    .card(carta.getName())
                    .cardDescription(carta.getDescription())
                    .imageUrl(carta.getImageUrl())
                    .order(i + 1)
                    .build());
        }

        sessao.getLayers().add(camadaPrincipal);
        sessionRepository.save(sessao);

        return DrawResponseDTO.builder()
                .sessionId(sessao.getId())
                .spread("Tiragem Livre")
                .deck(deck.getName())
                .cards(resultado)
                .message("Tiragem livre de " + request.getDrawCount() + " carta(s) realizada com sucesso.")
                .build();
    }

    // ─────────────────────────────────────────────
    // CONTINUAR SESSÃO
    // ─────────────────────────────────────────────

    private DrawResponseDTO continuarSessao(DrawRequestDTO request) {
        ReadingSession sessao = sessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new RuntimeException("Sessão não encontrada com id: " + request.getSessionId()));

        if (sessao.getStatus() != SessionStatus.ACTIVE) {
            throw new IllegalStateException("Sessão não está ativa.");
        }

        if (!sessao.getSettings().isContinueSession()) {
            throw new IllegalStateException("Essa sessão não permite continuação.");
        }

        Deck deck = sessao.getDeck();
        List<Card> cartas = cardRepository.findByDeckId(deck.getId());

        // Cartas já usadas (para evitar repetição se configurado)
        List<Long> idsJaUsados = new ArrayList<>();
        if (!sessao.getSettings().isAllowRepeats()) {
            sessao.getLayers().forEach(layer ->
                layer.getDrawnCards().forEach(dc -> idsJaUsados.add(dc.getCard().getId()))
            );
        }

        List<Card> disponiveis = sessao.getSettings().isAllowRepeats()
                ? cartas
                : cartas.stream().filter(c -> !idsJaUsados.contains(c.getId())).toList();

        if (disponiveis.isEmpty()) {
            throw new IllegalStateException("Todas as cartas já foram sorteadas nessa sessão.");
        }

        int quantidade = request.getDrawCount() != null ? request.getDrawCount() : 1;
        List<Card> sorteadas = shuffleEngine.sortear(disponiveis, quantidade, sessao.getSettings().isAllowRepeats());

        ReadingLayer novaCamada = criarCamada(sessao, "CLARIFICATION");
        List<DrawnCardDTO> resultado = new ArrayList<>();

        for (int i = 0; i < sorteadas.size(); i++) {
            Card carta = sorteadas.get(i);
            String label = "Carta " + (i + 1);

            DrawnCard drawnCard = DrawnCard.builder()
                    .card(carta)
                    .layer(novaCamada)
                    .drawOrder(i + 1)
                    .positionLabel(label)
                    .build();

            novaCamada.getDrawnCards().add(drawnCard);

            resultado.add(DrawnCardDTO.builder()
                    .position(label)
                    .card(carta.getName())
                    .cardDescription(carta.getDescription())
                    .imageUrl(carta.getImageUrl())
                    .order(i + 1)
                    .build());
        }

        sessao.getLayers().add(novaCamada);
        sessionRepository.save(sessao);

        return DrawResponseDTO.builder()
                .sessionId(sessao.getId())
                .spread("Continuação")
                .deck(deck.getName())
                .cards(resultado)
                .message("Sessão continuada com " + quantidade + " carta(s) adicional(is).")
                .build();
    }

    // ─────────────────────────────────────────────
    // HELPERS PRIVADOS
    // ─────────────────────────────────────────────

    private ReadingSession criarSessao(Deck deck, ReadingSettings settings) {
        return ReadingSession.builder()
                .deck(deck)
                .settings(settings)
                .status(SessionStatus.ACTIVE)
                .build();
    }

    private ReadingLayer criarCamada(ReadingSession sessao, String tipo) {
        return ReadingLayer.builder()
                .session(sessao)
                .type(tipo)
                .build();
    }

    private ReadingSettings buildSettings(ReadingSettingsDTO dto) {
        if (dto == null) return new ReadingSettings();
        return ReadingSettings.builder()
                .allowRepeats(dto.isAllowRepeats())
                .useReversedCards(dto.isUseReversedCards())
                .showDeckBottom(dto.isShowDeckBottom())
                .continueSession(dto.isContinueSession())
                .build();
    }

    /**
     * Busca sessão por ID (para consulta de histórico).
     */
    public ReadingSession buscarSessaoPorId(Long id) {
        return sessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sessão não encontrada com id: " + id));
    }

    /**
     * Lista todas as sessões.
     */
    public List<ReadingSession> listarSessoes() {
        return sessionRepository.findAll();
    }
}
