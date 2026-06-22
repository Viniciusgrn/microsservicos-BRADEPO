package com.farmacia.modelo;

public class Pedido {

    private final String produto;
    private final int quantidade;

    public Pedido(String produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public String getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String paraMensagem() {
        return "Pedido|Produto:" + produto + "|Quantidade:" + quantidade;
    }
}
