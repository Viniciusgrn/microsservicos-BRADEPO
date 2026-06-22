package com.farmacia.farmacia;

import com.farmacia.ans.AnsClient;
import com.farmacia.ans.AnsScheduler;
import com.farmacia.fornecedor.Fornecedor;
import com.farmacia.modelo.NotaFiscal;
import com.farmacia.modelo.Pedido;
import com.farmacia.modelo.Receita;
import com.farmacia.sefaz.SefazClient;

public class FarmaciaService {

    private final SefazClient sefaz;
    private final AnsClient ans;
    private final AnsScheduler ansScheduler;
    private final Fornecedor fornecedorA;
    private final Fornecedor fornecedorB;

    public FarmaciaService(SefazClient sefaz, AnsClient ans, AnsScheduler ansScheduler,
            Fornecedor fornecedorA, Fornecedor fornecedorB) {
        this.sefaz = sefaz;
        this.ans = ans;
        this.ansScheduler = ansScheduler;
        this.fornecedorA = fornecedorA;
        this.fornecedorB = fornecedorB;
    }

    public void venderMedicamentoComum(String cpfCliente, String produto, double valor, Pedido reposicao) {
        System.out.println("Iniciando venda comum de " + produto);

        NotaFiscal nota = new NotaFiscal(cpfCliente, produto, valor, false);

        Thread tSefaz = new Thread(() -> sefaz.enviarNotaFiscal(nota), "SEFAZ-Thread");
        Thread tFornA = new Thread(() -> {
            boolean ok = fornecedorA.enviarPedido(reposicao);
            System.out.println("Fornecedor A respondeu: " + (ok ? "SUCESSO" : "ERRO"));
        }, "Fornecedor-A-Thread");
        Thread tFornB = new Thread(() -> {
            boolean ok = fornecedorB.enviarPedido(reposicao);
            System.out.println("Fornecedor B respondeu: " + (ok ? "SUCESSO" : "ERRO"));
        }, "Fornecedor-B-Thread");

        tSefaz.start();
        tFornA.start();
        tFornB.start();

        aguardar(tSefaz, tFornA, tFornB);

        System.out.println("Venda comum concluida");
    }

    public void venderMedicamentoControlado(String cpfCliente, String produto, double valor,
            Receita receita, Pedido reposicao) {
        System.out.println("Iniciando venda controlada de " + produto);

        NotaFiscal nota = new NotaFiscal(cpfCliente, produto, valor, true);

        Thread tSefaz = new Thread(() -> sefaz.enviarNotaFiscal(nota), "SEFAZ-Thread");
        Thread tAnsImediato = new Thread(() -> ans.enviarCopiaReceita(receita), "ANS-Thread");
        Thread tFornA = new Thread(() -> {
            boolean ok = fornecedorA.enviarPedido(reposicao);
            System.out.println("Fornecedor A respondeu: " + (ok ? "SUCESSO" : "ERRO"));
        }, "Fornecedor-A-Thread");
        Thread tFornB = new Thread(() -> {
            boolean ok = fornecedorB.enviarPedido(reposicao);
            System.out.println("Fornecedor B respondeu: " + (ok ? "SUCESSO" : "ERRO"));
        }, "Fornecedor-B-Thread");

        tSefaz.start();
        tAnsImediato.start();
        tFornA.start();
        tFornB.start();

        ansScheduler.registrarReceita(receita);

        aguardar(tSefaz, tAnsImediato, tFornA, tFornB);

        System.out.println("Venda controlada concluida");
    }

    private void aguardar(Thread... threads) {
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Espera interrompida: " + t.getName());
            }
        }
    }
}
