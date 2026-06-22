package com.farmacia.modelo;

public class NotaFiscal {

    private final String cpfCliente;
    private final String produto;
    private final double valor;
    private final boolean medicamentoControlado;
    private final long dataEmissao;

    public NotaFiscal(String cpfCliente, String produto, double valor, boolean medicamentoControlado) {
        this.cpfCliente = cpfCliente;
        this.produto = produto;
        this.valor = valor;
        this.medicamentoControlado = medicamentoControlado;
        this.dataEmissao = System.currentTimeMillis();
    }

    public String getCpfCliente() {
        return cpfCliente;
    }

    public String getProduto() {
        return produto;
    }

    public double getValor() {
        return valor;
    }

    public boolean isMedicamentoControlado() {
        return medicamentoControlado;
    }

    public long getDataEmissao() {
        return dataEmissao;
    }

    public String paraMensagem() {
        return "NFe|CPF:" + cpfCliente
                + "|Produto:" + produto
                + "|Valor:R$ " + String.format("%.2f", valor)
                + "|Controlado:" + (medicamentoControlado ? "Sim" : "Nao")
                + "|Data:" + dataEmissao;
    }
}
