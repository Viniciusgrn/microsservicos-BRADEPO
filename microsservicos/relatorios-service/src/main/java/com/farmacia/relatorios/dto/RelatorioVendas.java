package com.farmacia.relatorios.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RelatorioVendas(
        LocalDateTime inicio,
        LocalDateTime fim,
        long quantidadeVendas,
        BigDecimal totalFaturado,
        BigDecimal totalComissoes) {
}
