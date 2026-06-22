package com.farmacia.sefaz;

import com.farmacia.modelo.NotaFiscal;
import java.util.Random;

public class SimulatedSefazClient implements SefazClient {

    private final Random random = new Random();

    @Override
    public String enviarNotaFiscal(NotaFiscal nota) {
        System.out.println("SEFAZ recebeu NF-e: " + nota.paraMensagem());

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "ERRO";
        }

        boolean autorizada = random.nextInt(10) < 9;
        String protocolo;
        if (autorizada) {
            protocolo = "NFAUT" + System.currentTimeMillis();
            System.out.println("SEFAZ autorizou NF-e, protocolo " + protocolo);
        } else {
            protocolo = "NFREJ" + System.currentTimeMillis();
            System.out.println("SEFAZ rejeitou NF-e, protocolo " + protocolo);
        }
        return protocolo;
    }
}
