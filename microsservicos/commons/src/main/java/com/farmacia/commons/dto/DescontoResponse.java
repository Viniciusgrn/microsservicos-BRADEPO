package com.farmacia.commons.dto;

import com.farmacia.commons.enums.OrigemDesconto;
import java.math.BigDecimal;

public record DescontoResponse(BigDecimal percentual, BigDecimal valorDesconto, OrigemDesconto origem) {
}
