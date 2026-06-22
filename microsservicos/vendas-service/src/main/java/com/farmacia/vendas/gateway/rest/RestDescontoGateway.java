package com.farmacia.vendas.gateway.rest;

import com.farmacia.commons.dto.DescontoRequest;
import com.farmacia.commons.dto.DescontoResponse;
import com.farmacia.commons.gateway.DescontoGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Profile("rest")
public class RestDescontoGateway implements DescontoGateway {

    private final RestClient restClient;
    private final String clientesUrl;

    public RestDescontoGateway(RestClient restClient,
            @Value("${farmacia.servicos.clientes-url}") String clientesUrl) {
        this.restClient = restClient;
        this.clientesUrl = clientesUrl;
    }

    @Override
    public DescontoResponse calcular(DescontoRequest request) {
        return restClient.post()
                .uri(clientesUrl + "/clientes/desconto")
                .body(request)
                .retrieve()
                .body(DescontoResponse.class);
    }
}
