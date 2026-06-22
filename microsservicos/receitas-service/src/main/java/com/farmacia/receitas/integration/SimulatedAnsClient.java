package com.farmacia.receitas.integration;

import com.farmacia.receitas.domain.Receita;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class SimulatedAnsClient implements AnsClient {

    @Override
    public String enviarCopiaReceita(Receita receita) {
        return "ANS-" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }
}
