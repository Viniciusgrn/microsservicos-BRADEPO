package com.farmacia.sefaz;

import com.farmacia.modelo.NotaFiscal;

public interface SefazClient {
    String enviarNotaFiscal(NotaFiscal nota);
}
