package com.farmacia.fiscal.integration;

import com.farmacia.fiscal.domain.NotaFiscal;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class SimulatedSefazClient implements SefazClient {

    @Override
    public String enviarNotaFiscal(NotaFiscal nota) {
        return "SEFAZ-" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
    }
}
