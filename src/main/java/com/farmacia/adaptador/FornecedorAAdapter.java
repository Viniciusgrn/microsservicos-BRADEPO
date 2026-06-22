package com.farmacia.adaptador;

import com.farmacia.fornecedor.Fornecedor;
import com.farmacia.modelo.Pedido;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.concurrent.atomic.AtomicInteger;

public class FornecedorAAdapter implements Fornecedor {

    private static final Path PASTA_ENTRADA = Paths.get("legado-cobol", "entrada");
    private static final Path PASTA_SAIDA = Paths.get("legado-cobol", "saida");
    private static final long TIMEOUT_MS = 8000;
    private final AtomicInteger contador = new AtomicInteger(1);

    public FornecedorAAdapter() {
        try {
            Files.createDirectories(PASTA_ENTRADA);
            Files.createDirectories(PASTA_SAIDA);
        } catch (IOException e) {
            System.err.println("Falha ao criar pastas do legado COBOL: " + e.getMessage());
        }
    }

    @Override
    public boolean enviarPedido(Pedido pedido) {
        int numero = contador.getAndIncrement();
        String nomeArquivo = "PEDIDO_" + String.format("%04d", numero) + ".DAT";
        Path arquivoEntrada = PASTA_ENTRADA.resolve(nomeArquivo);
        Path arquivoResposta = PASTA_SAIDA.resolve(nomeArquivo + ".RES");

        System.out.println("Gerando arquivo sequencial COBOL: " + nomeArquivo);

        try (BufferedWriter writer = Files.newBufferedWriter(arquivoEntrada,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write(formatarRegistroSequencial(pedido));
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Erro ao gravar arquivo COBOL: " + e.getMessage());
            return false;
        }

        long inicio = System.currentTimeMillis();
        while (System.currentTimeMillis() - inicio < TIMEOUT_MS) {
            if (Files.exists(arquivoResposta)) {
                try (BufferedReader reader = Files.newBufferedReader(arquivoResposta)) {
                    String resposta = reader.readLine();
                    System.out.println("Resposta COBOL: " + resposta);
                    Files.deleteIfExists(arquivoResposta);
                    return resposta != null && resposta.startsWith("STATUS:OK");
                } catch (IOException e) {
                    System.err.println("Erro ao ler resposta COBOL: " + e.getMessage());
                    return false;
                }
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        System.err.println("Timeout aguardando resposta COBOL");
        return false;
    }

    private String formatarRegistroSequencial(Pedido pedido) {
        String produto = pedido.getProduto();
        if (produto.length() > 30) {
            produto = produto.substring(0, 30);
        } else {
            produto = String.format("%-30s", produto);
        }
        String quantidade = String.format("%06d", pedido.getQuantidade());
        return produto + quantidade;
    }
}
