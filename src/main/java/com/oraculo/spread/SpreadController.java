package com.oraculo.spread;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller de Spread.
 * Gerencia os tipos de tiragem disponíveis.
 */
@RestController
@RequestMapping("/spreads")
@RequiredArgsConstructor
public class SpreadController {

    private final SpreadService spreadService;

    @GetMapping
    public ResponseEntity<List<Spread>> listarTodos() {
        return ResponseEntity.ok(spreadService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Spread> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(spreadService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Spread> criar(@Valid @RequestBody Spread spread) {
        return ResponseEntity.status(HttpStatus.CREATED).body(spreadService.salvar(spread));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        spreadService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
