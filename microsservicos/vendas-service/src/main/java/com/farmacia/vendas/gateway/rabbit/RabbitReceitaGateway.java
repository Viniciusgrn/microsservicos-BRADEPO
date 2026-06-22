package com.farmacia.vendas.gateway.rabbit;

import com.farmacia.commons.dto.ReceitaRequest;
import com.farmacia.commons.gateway.ReceitaGateway;
import com.farmacia.commons.messaging.RabbitNames;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class RabbitReceitaGateway implements ReceitaGateway {

    private final RabbitTemplate rabbitTemplate;

    public RabbitReceitaGateway(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void registrar(ReceitaRequest request) {
        rabbitTemplate.convertAndSend(
                RabbitNames.EXCHANGE,
                RabbitNames.RK_RECEITA_REGISTRAR,
                request);
    }
}
