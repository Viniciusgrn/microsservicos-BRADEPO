package com.farmacia.vendas.gateway.rabbit;

import com.farmacia.commons.dto.DescontoRequest;
import com.farmacia.commons.dto.DescontoResponse;
import com.farmacia.commons.gateway.DescontoGateway;
import com.farmacia.commons.messaging.RabbitNames;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class RabbitDescontoGateway implements DescontoGateway {

    private final RabbitTemplate rabbitTemplate;

    public RabbitDescontoGateway(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public DescontoResponse calcular(DescontoRequest request) {
        return rabbitTemplate.convertSendAndReceiveAsType(
                RabbitNames.EXCHANGE,
                RabbitNames.RK_DESCONTO_CALCULAR,
                request,
                new ParameterizedTypeReference<DescontoResponse>() {
                });
    }
}
