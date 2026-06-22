package com.farmacia.clientes.gateway.rabbit;

import com.farmacia.commons.dto.ConsultaPercentual;
import com.farmacia.commons.gateway.FarmaciaGateway;
import com.farmacia.commons.messaging.RabbitNames;
import java.math.BigDecimal;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class RabbitFarmaciaGateway implements FarmaciaGateway {

    private final RabbitTemplate rabbitTemplate;

    public RabbitFarmaciaGateway(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public BigDecimal percentualProgressivo(Long farmaciaId, BigDecimal valorAcumulado) {
        return rabbitTemplate.convertSendAndReceiveAsType(
                RabbitNames.EXCHANGE,
                RabbitNames.RK_FARMACIA_PERCENTUAL,
                new ConsultaPercentual(farmaciaId, valorAcumulado),
                new ParameterizedTypeReference<BigDecimal>() {
                });
    }
}
