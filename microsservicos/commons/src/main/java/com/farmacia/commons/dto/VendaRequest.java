package com.farmacia.commons.dto;

import com.farmacia.commons.enums.CanalVenda;
import java.util.List;

public record VendaRequest(
        CanalVenda canal,
        Long farmaciaId,
        String cpfNota,
        Long clienteId,
        String vendedor,
        List<ItemVendaRequest> itens,
        DadosControlado dadosControlado) {
}
