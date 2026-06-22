package com.farmacia.vendas.gateway.rabbit;

import com.farmacia.commons.dto.NotaFiscalRequest;
import com.farmacia.commons.gateway.FiscalGateway;
import com.farmacia.commons.messaging.RabbitNames;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class RabbitFiscalGateway implements FiscalGateway {

    private final RabbitTemplate rabbitTemplate;

    public RabbitFiscalGateway(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void emitir(NotaFiscalRequest request) {
        rabbitTemplate.convertAndSend(
                RabbitNames.EXCHANGE,
                RabbitNames.RK_FISCAL_EMITIR,
                request);
    }
}
