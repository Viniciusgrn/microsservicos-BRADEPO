package com.farmacia.farmacia.messaging;

import com.farmacia.commons.dto.ConsultaPercentual;
import com.farmacia.commons.messaging.RabbitNames;
import com.farmacia.farmacia.service.FarmaciaService;
import java.math.BigDecimal;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class FarmaciaListener {

    private final FarmaciaService service;

    public FarmaciaListener(FarmaciaService service) {
        this.service = service;
    }

    @RabbitListener(queues = RabbitNames.Q_FARMACIA_PERCENTUAL)
    public BigDecimal percentual(ConsultaPercentual consulta) {
        return service.calcularPercentual(consulta.farmaciaId(), consulta.valorAcumulado());
    }
}
