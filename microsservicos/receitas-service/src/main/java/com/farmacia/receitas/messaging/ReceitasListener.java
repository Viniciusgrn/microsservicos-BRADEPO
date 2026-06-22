package com.farmacia.receitas.messaging;

import com.farmacia.commons.dto.ReceitaRequest;
import com.farmacia.commons.messaging.RabbitNames;
import com.farmacia.receitas.service.ReceitaService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class ReceitasListener {

    private final ReceitaService service;

    public ReceitasListener(ReceitaService service) {
        this.service = service;
    }

    @RabbitListener(queues = RabbitNames.Q_RECEITA_REGISTRAR)
    public void registrar(ReceitaRequest request) {
        service.registrar(request);
    }
}
