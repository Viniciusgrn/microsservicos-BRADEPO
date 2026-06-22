package com.farmacia.commons.dto;

import java.math.BigDecimal;

public record ItemDesconto(Long produtoId, BigDecimal valor, BigDecimal descontoLaboratorio) {
}
