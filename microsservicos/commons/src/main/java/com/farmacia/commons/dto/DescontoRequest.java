package com.farmacia.commons.dto;

import java.math.BigDecimal;
import java.util.List;

public record DescontoRequest(Long farmaciaId, Long clienteId, BigDecimal valorBruto, List<ItemDesconto> itens) {
}
