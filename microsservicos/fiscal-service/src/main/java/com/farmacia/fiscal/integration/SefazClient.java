package com.farmacia.fiscal.integration;

import com.farmacia.fiscal.domain.NotaFiscal;

public interface SefazClient {
    String enviarNotaFiscal(NotaFiscal nota);
}
