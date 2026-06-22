package com.farmacia.receitas.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AnsScheduler {

    private final ReceitaService service;

    public AnsScheduler(ReceitaService service) {
        this.service = service;
    }

    @Scheduled(fixedRateString = "${farmacia.ans.intervalo-ms:60000}", initialDelayString = "${farmacia.ans.atraso-inicial-ms:15000}")
    public void enviarReceitasPendentes() {
        service.enviarPendentesAns();
    }
}
