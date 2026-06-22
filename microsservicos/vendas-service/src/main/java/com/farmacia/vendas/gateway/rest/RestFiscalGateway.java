package com.farmacia.vendas.gateway.rest;

import com.farmacia.commons.dto.NotaFiscalRequest;
import com.farmacia.commons.gateway.FiscalGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Profile("rest")
public class RestFiscalGateway implements FiscalGateway {

    private final RestClient restClient;
    private final String fiscalUrl;

    public RestFiscalGateway(RestClient restClient,
            @Value("${farmacia.servicos.fiscal-url}") String fiscalUrl) {
        this.restClient = restClient;
        this.fiscalUrl = fiscalUrl;
    }

    @Override
    public void emitir(NotaFiscalRequest request) {
        restClient.post()
                .uri(fiscalUrl + "/notas")
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
}
