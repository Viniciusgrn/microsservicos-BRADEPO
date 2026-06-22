package com.farmacia.ans;

import com.farmacia.modelo.Receita;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class AnsScheduler {

    private final AnsClient ansClient;
    private final Queue<Receita> filaReceitas = new ConcurrentLinkedQueue<>();
    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

    public AnsScheduler(AnsClient ansClient) {
        this.ansClient = ansClient;
    }

    public void registrarReceita(Receita receita) {
        filaReceitas.offer(receita);
        System.out.println("Receita enfileirada para envio periodico a ANS");
    }

    public void iniciar(long delayInicialMs, long intervaloMs) {
        executor.scheduleAtFixedRate(this::enviarLote, delayInicialMs, intervaloMs, TimeUnit.MILLISECONDS);
        System.out.println("Envio periodico para ANS iniciado");
    }

    private void enviarLote() {
        if (filaReceitas.isEmpty()) {
            System.out.println("Sem receitas pendentes neste ciclo");
            return;
        }
        System.out.println("Enviando lote periodico de receitas para ANS");
        Receita receita;
        while ((receita = filaReceitas.poll()) != null) {
            ansClient.enviarCopiaReceita(receita);
        }
    }

    public void parar() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            executor.shutdownNow();
        }
    }
}
