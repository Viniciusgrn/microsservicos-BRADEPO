package com.farmacia.fiscal.messaging;

import com.farmacia.commons.dto.NotaFiscalRequest;
import com.farmacia.commons.messaging.RabbitNames;
import com.farmacia.fiscal.service.FiscalService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class FiscalListener {

    private final FiscalService service;

    public FiscalListener(FiscalService service) {
        this.service = service;
    }

    @RabbitListener(queues = RabbitNames.Q_FISCAL_EMITIR)
    public void emitir(NotaFiscalRequest request) {
        service.emitir(request);
    }
}
