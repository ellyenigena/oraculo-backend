package com.oraculo.reading;

import com.oraculo.reading.dto.DrawRequestDTO;
import com.oraculo.reading.dto.DrawResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ReadingController — controller do sorteio.
 *
 * Responsabilidade: apenas receber requisição e devolver resposta.
 * NÃO embaralha, NÃO interpreta, NÃO salva diretamente.
 *
 * Fluxo:
 * Controller → ReadingService → ShuffleEngine → Repository
 *
 * Endpoints:
 * POST /readings/draw         → sorteia (estruturado ou livre)
 * GET  /readings/sessions     → lista sessões
 * GET  /readings/sessions/{id} → detalha uma sessão
 */
@RestController
@RequestMapping("/readings")
@RequiredArgsConstructor
public class ReadingController {

    private final ReadingService readingService;

    /**
     * POST /readings/draw
     *
     * A meta da primeira etapa:
     * Recebe o deck e o spread (ou drawCount), sorteia, retorna.
     *
     * Exemplos de body:
     *
     * Tiragem estruturada:
     * { "deckId": 1, "spreadId": 1 }
     *
     * Tiragem livre:
     * { "deckId": 1, "drawCount": 5 }
     *
     * Continuar sessão:
     * { "deckId": 1, "sessionId": 10, "drawCount": 2 }
     *
     * Com configurações:
     * {
     *   "deckId": 1,
     *   "spreadId": 1,
     *   "settings": {
     *     "allowRepeats": false,
     *     "showDeckBottom": true,
     *     "continueSession": true
     *   }
     * }
     */
    @PostMapping("/draw")
    public ResponseEntity<DrawResponseDTO> draw(@RequestBody DrawRequestDTO request) {
        DrawResponseDTO resposta = readingService.draw(request);
        return ResponseEntity.ok(resposta);
    }

    /**
     * GET /readings/sessions
     * Lista todas as sessões de leitura.
     */
    @GetMapping("/sessions")
    public ResponseEntity<List<ReadingSession>> listarSessoes() {
        return ResponseEntity.ok(readingService.listarSessoes());
    }

    /**
     * GET /readings/sessions/{id}
     * Detalha uma sessão específica.
     */
    @GetMapping("/sessions/{id}")
    public ResponseEntity<ReadingSession> buscarSessao(@PathVariable Long id) {
        return ResponseEntity.ok(readingService.buscarSessaoPorId(id));
    }
}
