package com.farmacia.adaptador;

import com.farmacia.fornecedor.Fornecedor;
import com.farmacia.modelo.Pedido;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class FornecedorBAdapter implements Fornecedor {

    private final String host;
    private final int porta;

    public FornecedorBAdapter(String host, int porta) {
        this.host = host;
        this.porta = porta;
    }

    @Override
    public boolean enviarPedido(Pedido pedido) {
        System.out.println("Conectando ao SOAP do Delphi em " + host + ":" + porta);

        try (Socket socket = new Socket(host, porta);
                PrintWriter writer = new PrintWriter(
                        new java.io.OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {

            socket.setSoTimeout(8000);

            String envelope = montarEnvelopeSoap(pedido);
            System.out.println("Enviando envelope SOAP: " + envelope);
            writer.println(envelope);

            String resposta = reader.readLine();
            System.out.println("Resposta SOAP: " + resposta);

            return resposta != null && resposta.contains("<status>OK</status>");

        } catch (IOException e) {
            System.err.println("Falha na comunicacao SOAP com Delphi: " + e.getMessage());
            return false;
        }
    }

    private String montarEnvelopeSoap(Pedido pedido) {
        return "<soap:Envelope><soap:Body><pedido>"
                + "<produto>" + pedido.getProduto() + "</produto>"
                + "<quantidade>" + pedido.getQuantidade() + "</quantidade>"
                + "</pedido></soap:Body></soap:Envelope>";
    }
}
