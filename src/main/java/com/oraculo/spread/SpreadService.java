package com.oraculo.spread;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service de Spread.
 * Gerencia tipos de tiragem e suas posições.
 */
@Service
@RequiredArgsConstructor
public class SpreadService {

    private final SpreadRepository spreadRepository;

    public List<Spread> listarTodos() {
        return spreadRepository.findAll();
    }

    public Spread buscarPorId(Long id) {
        return spreadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tiragem não encontrada com id: " + id));
    }

    public Spread salvar(Spread spread) {
        // Garante que as posições conhecem o spread
        if (spread.getPositions() != null) {
            spread.getPositions().forEach(position -> position.setSpread(spread));
        }
        return spreadRepository.save(spread);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        spreadRepository.deleteById(id);
    }
}
