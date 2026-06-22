package com.farmacia.vendas.gateway.rest;

import com.farmacia.commons.dto.BaixaEstoqueRequest;
import com.farmacia.commons.dto.ItemBaixa;
import com.farmacia.commons.dto.ProdutoDisponibilidade;
import com.farmacia.commons.gateway.EstoqueGateway;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Profile("rest")
public class RestEstoqueGateway implements EstoqueGateway {

    private final RestClient restClient;
    private final String catalogoUrl;

    public RestEstoqueGateway(RestClient restClient,
            @Value("${farmacia.servicos.catalogo-url}") String catalogoUrl) {
        this.restClient = restClient;
        this.catalogoUrl = catalogoUrl;
    }

    @Override
    public ProdutoDisponibilidade consultar(Long produtoId, int quantidade) {
        return restClient.get()
                .uri(catalogoUrl + "/produtos/{id}/disponibilidade?quantidade={qtd}", produtoId, quantidade)
                .retrieve()
                .body(ProdutoDisponibilidade.class);
    }

    @Override
    public void baixar(List<ItemBaixa> itens) {
        restClient.post()
                .uri(catalogoUrl + "/produtos/baixa")
                .body(new BaixaEstoqueRequest(itens))
                .retrieve()
                .toBodilessEntity();
    }
}
