package com.farmacia.commons.dto;

import com.farmacia.commons.enums.CanalVenda;
import java.math.BigDecimal;

public record NotaFiscalRequest(
        String cpf,
        BigDecimal valorTotal,
        String descricao,
        boolean controlado,
        CanalVenda canal) {
}
