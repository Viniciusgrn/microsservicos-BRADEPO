package com.farmacia.vendas.gateway.rest;

import com.farmacia.commons.dto.ReceitaRequest;
import com.farmacia.commons.gateway.ReceitaGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Profile("rest")
public class RestReceitaGateway implements ReceitaGateway {

    private final RestClient restClient;
    private final String receitasUrl;

    public RestReceitaGateway(RestClient restClient,
            @Value("${farmacia.servicos.receitas-url}") String receitasUrl) {
        this.restClient = restClient;
        this.receitasUrl = receitasUrl;
    }

    @Override
    public void registrar(ReceitaRequest request) {
        restClient.post()
                .uri(receitasUrl + "/receitas")
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
}
