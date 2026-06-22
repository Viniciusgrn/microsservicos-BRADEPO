package com.farmacia.clientes.gateway.rest;

import com.farmacia.commons.gateway.FarmaciaGateway;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Profile("rest")
public class RestFarmaciaGateway implements FarmaciaGateway {

    private final RestClient restClient;
    private final String farmaciaUrl;

    public RestFarmaciaGateway(RestClient restClient,
            @Value("${farmacia.servicos.farmacia-url}") String farmaciaUrl) {
        this.restClient = restClient;
        this.farmaciaUrl = farmaciaUrl;
    }

    @Override
    public BigDecimal percentualProgressivo(Long farmaciaId, BigDecimal valorAcumulado) {
        return restClient.get()
                .uri(farmaciaUrl + "/farmacias/{id}/percentual?valor={valor}", farmaciaId, valorAcumulado)
                .retrieve()
                .body(BigDecimal.class);
    }
}
