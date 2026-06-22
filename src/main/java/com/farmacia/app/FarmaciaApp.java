package com.farmacia.app;

import com.farmacia.adaptador.FornecedorAAdapter;
import com.farmacia.adaptador.FornecedorBAdapter;
import com.farmacia.ans.AnsClient;
import com.farmacia.ans.AnsScheduler;
import com.farmacia.ans.SimulatedAnsClient;
import com.farmacia.farmacia.FarmaciaService;
import com.farmacia.fornecedor.Fornecedor;
import com.farmacia.modelo.Pedido;
import com.farmacia.modelo.Receita;
import com.farmacia.sefaz.SefazClient;
import com.farmacia.sefaz.SimulatedSefazClient;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FarmaciaApp {

    private static final int PORTA_FORNECEDOR_B = 7071;

    public static void main(String[] args) {
        System.out.println("Sistema da farmacia iniciado");

        List<Process> processosLegados = new ArrayList<>();
        try {
            processosLegados.add(iniciarProcesso("com.farmacia.app.FornecedorAApp"));
            processosLegados.add(iniciarProcesso("com.farmacia.app.FornecedorBApp", String.valueOf(PORTA_FORNECEDOR_B)));
        } catch (IOException e) {
            System.err.println("Falha ao iniciar processos legados: " + e.getMessage());
            return;
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            for (Process p : processosLegados) {
                if (p.isAlive()) {
                    p.destroy();
                }
            }
        }));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        SefazClient sefaz = new SimulatedSefazClient();
        AnsClient ans = new SimulatedAnsClient();
        AnsScheduler ansScheduler = new AnsScheduler(ans);
        ansScheduler.iniciar(5000, 15000);

        Fornecedor fornecedorA = new FornecedorAAdapter();
        Fornecedor fornecedorB = new FornecedorBAdapter("localhost", PORTA_FORNECEDOR_B);

        FarmaciaService service = new FarmaciaService(sefaz, ans, ansScheduler, fornecedorA, fornecedorB);

        service.venderMedicamentoComum(
                "123.456.789-00",
                "Dipirona 500mg",
                12.50,
                new Pedido("Dipirona 500mg", 100));

        service.venderMedicamentoControlado(
                "987.654.321-00",
                "Clonazepam 2mg",
                28.90,
                new Receita("987.654.321-00", "Clonazepam 2mg", "Dr. Joao Silva CRM 12345"),
                new Pedido("Clonazepam 2mg", 30));

        service.venderMedicamentoComum(
                "555.666.777-00",
                "Loratadina 10mg",
                18.00,
                new Pedido("Loratadina 10mg", 50));

        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Encerrando sistema");
        ansScheduler.parar();
        for (Process p : processosLegados) {
            if (p.isAlive()) {
                p.destroy();
            }
        }
    }

    private static Process iniciarProcesso(String classeMain, String... argumentos) throws IOException {
        String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
        String classpath = System.getProperty("java.class.path");

        List<String> comando = new ArrayList<>();
        comando.add(javaBin);
        comando.add("-cp");
        comando.add(classpath);
        comando.add(classeMain);
        for (String arg : argumentos) {
            comando.add(arg);
        }

        ProcessBuilder pb = new ProcessBuilder(comando);
        pb.inheritIO();
        Process processo = pb.start();
        System.out.println("Processo legado iniciado: " + classeMain + " (PID " + processo.pid() + ")");
        return processo;
    }
}
