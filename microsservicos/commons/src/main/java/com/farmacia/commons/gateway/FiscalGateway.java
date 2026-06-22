package com.farmacia.commons.gateway;

import com.farmacia.commons.dto.NotaFiscalRequest;

public interface FiscalGateway {
    void emitir(NotaFiscalRequest request);
}
