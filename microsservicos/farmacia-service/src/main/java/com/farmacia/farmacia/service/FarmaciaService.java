package com.farmacia.farmacia.service;

import com.farmacia.farmacia.domain.FaixaDesconto;
import com.farmacia.farmacia.domain.Farmacia;
import com.farmacia.farmacia.domain.FarmaciaRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FarmaciaService {

    private final FarmaciaRepository repository;

    public FarmaciaService(FarmaciaRepository repository) {
        this.repository = repository;
    }

    public Farmacia cadastrar(Farmacia farmacia) {
        return repository.save(farmacia);
    }

    public List<Farmacia> listar() {
        return repository.findAll();
    }

    @Transactional
    public Farmacia adicionarFaixa(Long farmaciaId, FaixaDesconto faixa) {
        Farmacia farmacia = repository.findById(farmaciaId)
                .orElseThrow(() -> new IllegalArgumentException("Farmacia nao encontrada: " + farmaciaId));
        farmacia.getFaixas().add(faixa);
        return repository.save(farmacia);
    }

    @Transactional(readOnly = true)
    public BigDecimal calcularPercentual(Long farmaciaId, BigDecimal valorAcumulado) {
        if (farmaciaId == null) {
            return BigDecimal.ZERO;
        }
        Farmacia farmacia = repository.findById(farmaciaId).orElse(null);
        if (farmacia == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal melhor = BigDecimal.ZERO;
        for (FaixaDesconto faixa : farmacia.getFaixas()) {
            if (valorAcumulado.compareTo(faixa.getValorMinimo()) >= 0 && faixa.getPercentual().compareTo(melhor) > 0) {
                melhor = faixa.getPercentual();
            }
        }
        return melhor;
    }
}
