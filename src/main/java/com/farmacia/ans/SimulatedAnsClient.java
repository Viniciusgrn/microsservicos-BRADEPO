package com.farmacia.ans;

import com.farmacia.modelo.Receita;

public class SimulatedAnsClient implements AnsClient {

    @Override
    public String enviarCopiaReceita(Receita receita) {
        System.out.println("ANS recebeu copia de receita: " + receita.paraMensagem());

        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "ERRO";
        }

        String rastreio = "ANSREC" + System.currentTimeMillis();
        System.out.println("ANS registrou receita, rastreio " + rastreio);
        return rastreio;
    }
}
