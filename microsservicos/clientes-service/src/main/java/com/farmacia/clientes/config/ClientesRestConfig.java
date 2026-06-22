package com.farmacia.clientes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestClient;

@Configuration
@Profile("rest")
public class ClientesRestConfig {

    @Bean
    public RestClient restClient() {
        return RestClient.create();
    }
}
