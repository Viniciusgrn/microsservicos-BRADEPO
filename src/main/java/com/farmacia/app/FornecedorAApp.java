package com.farmacia.app;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Random;

public class FornecedorAApp {

    private static final Path PASTA_ENTRADA = Paths.get("legado-cobol", "entrada");
    private static final Path PASTA_SAIDA = Paths.get("legado-cobol", "saida");
    private static final Random random = new Random();

    public static void main(String[] args) {
        System.out.println("Processo COBOL iniciado, monitorando " + PASTA_ENTRADA.toAbsolutePath());

        try {
            Files.createDirectories(PASTA_ENTRADA);
            Files.createDirectories(PASTA_SAIDA);
        } catch (IOException e) {
            System.err.println("Erro ao preparar pastas COBOL: " + e.getMessage());
            return;
        }

        while (!Thread.currentThread().isInterrupted()) {
            processarArquivosPendentes();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private static void processarArquivosPendentes() {
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(PASTA_ENTRADA, "*.DAT")) {
            for (Path arquivo : stream) {
                processarArquivo(arquivo);
            }
        } catch (IOException e) {
            System.err.println("Erro ao listar pasta COBOL: " + e.getMessage());
        }
    }

    private static void processarArquivo(Path arquivo) {
        try (BufferedReader reader = Files.newBufferedReader(arquivo)) {
            String linha = reader.readLine();
            System.out.println("COBOL leu " + arquivo.getFileName() + ": '" + linha + "'");

            try {
                Thread.sleep(600);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            boolean sucesso = random.nextInt(10) < 8;
            String resposta;
            if (sucesso) {
                resposta = "STATUS:OK|CODIGO:" + System.currentTimeMillis();
            } else {
                resposta = "STATUS:ERRO|MOTIVO:ESTOQUE_INDISPONIVEL";
            }
            System.out.println("COBOL respondeu: " + resposta);

            Path arquivoResposta = PASTA_SAIDA.resolve(arquivo.getFileName().toString() + ".RES");
            try (BufferedWriter writer = Files.newBufferedWriter(arquivoResposta,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
                writer.write(resposta);
                writer.newLine();
            }
            Files.deleteIfExists(arquivo);
        } catch (IOException e) {
            System.err.println("Erro ao processar arquivo COBOL: " + e.getMessage());
        }
    }
}
