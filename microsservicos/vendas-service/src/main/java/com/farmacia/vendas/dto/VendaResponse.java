package com.farmacia.vendas.dto;

import com.farmacia.commons.enums.OrigemDesconto;
import java.math.BigDecimal;

public record VendaResponse(
        Long id,
        BigDecimal valorBruto,
        BigDecimal valorDesconto,
        BigDecimal valorTotal,
        BigDecimal comissao,
        OrigemDesconto origemDesconto) {
}
