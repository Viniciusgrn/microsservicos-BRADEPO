package com.farmacia.app;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class FornecedorBApp {

    private static final int PORTA = 7071;
    private static final Random random = new Random();

    public static void main(String[] args) {
        int porta = PORTA;
        if (args.length > 0) {
            try {
                porta = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Porta invalida, usando padrao " + PORTA);
            }
        }

        System.out.println("Processo Delphi iniciado, SOAP escutando na porta " + porta);

        try (ServerSocket servidor = new ServerSocket(porta)) {
            while (!Thread.currentThread().isInterrupted()) {
                Socket cliente = servidor.accept();
                Thread atendimento = new Thread(() -> atender(cliente), "Delphi-Worker");
                atendimento.setDaemon(true);
                atendimento.start();
            }
        } catch (IOException e) {
            System.err.println("Erro no servidor Delphi: " + e.getMessage());
        }
    }

    private static void atender(Socket cliente) {
        try (cliente;
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter writer = new PrintWriter(
                        new java.io.OutputStreamWriter(cliente.getOutputStream(), StandardCharsets.UTF_8), true)) {

            String envelope = reader.readLine();
            System.out.println("Delphi recebeu envelope SOAP: " + envelope);

            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            boolean sucesso = random.nextInt(10) < 8;
            String resposta;
            if (sucesso) {
                resposta = "<soap:Envelope><soap:Body><resposta>"
                        + "<status>OK</status>"
                        + "<protocolo>DLP" + System.currentTimeMillis() + "</protocolo>"
                        + "</resposta></soap:Body></soap:Envelope>";
            } else {
                resposta = "<soap:Envelope><soap:Body><resposta>"
                        + "<status>ERRO</status>"
                        + "<motivo>FALHA_DLL_DELPHI</motivo>"
                        + "</resposta></soap:Body></soap:Envelope>";
            }
            System.out.println("Delphi respondeu: " + resposta);
            writer.println(resposta);
        } catch (IOException e) {
            System.err.println("Erro no atendimento Delphi: " + e.getMessage());
        }
    }
}
