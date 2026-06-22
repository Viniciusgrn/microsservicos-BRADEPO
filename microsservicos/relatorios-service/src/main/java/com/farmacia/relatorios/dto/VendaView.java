package com.farmacia.relatorios.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record VendaView(
        Long id,
        String canal,
        BigDecimal valorTotal,
        BigDecimal comissao,
        LocalDateTime dataVenda,
        List<ItemView> itens) {
}
