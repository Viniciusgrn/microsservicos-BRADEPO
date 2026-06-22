package com.farmacia.clientes.messaging;

import com.farmacia.clientes.service.ClienteService;
import com.farmacia.commons.dto.DescontoRequest;
import com.farmacia.commons.dto.DescontoResponse;
import com.farmacia.commons.messaging.RabbitNames;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class ClientesListener {

    private final ClienteService service;

    public ClientesListener(ClienteService service) {
        this.service = service;
    }

    @RabbitListener(queues = RabbitNames.Q_DESCONTO_CALCULAR)
    public DescontoResponse calcular(DescontoRequest request) {
        return service.calcular(request);
    }
}
