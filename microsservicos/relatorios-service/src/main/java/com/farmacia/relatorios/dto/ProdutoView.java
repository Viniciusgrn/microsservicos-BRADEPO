package com.farmacia.relatorios.dto;

import java.math.BigDecimal;

public record ProdutoView(Long id, String nome, String tipo, BigDecimal preco, int estoque) {
}
