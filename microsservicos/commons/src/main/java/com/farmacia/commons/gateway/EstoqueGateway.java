package com.farmacia.commons.gateway;

import com.farmacia.commons.dto.ItemBaixa;
import com.farmacia.commons.dto.ProdutoDisponibilidade;
import java.util.List;

public interface EstoqueGateway {
    ProdutoDisponibilidade consultar(Long produtoId, int quantidade);

    void baixar(List<ItemBaixa> itens);
}
