package com.farmacia.commons.dto;

import com.farmacia.commons.enums.TipoProduto;
import java.math.BigDecimal;

public record ProdutoDisponibilidade(
        Long produtoId,
        String nome,
        TipoProduto tipo,
        BigDecimal preco,
        BigDecimal descontoLaboratorio,
        boolean disponivel,
        int estoqueAtual) {
}
