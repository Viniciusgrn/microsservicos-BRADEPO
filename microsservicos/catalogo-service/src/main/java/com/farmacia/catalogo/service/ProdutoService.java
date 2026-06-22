package com.farmacia.catalogo.service;

import com.farmacia.catalogo.domain.Produto;
import com.farmacia.catalogo.domain.ProdutoRepository;
import com.farmacia.commons.dto.ItemBaixa;
import com.farmacia.commons.dto.ProdutoDisponibilidade;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto cadastrar(Produto produto) {
        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public ProdutoDisponibilidade consultar(Long produtoId, int quantidade) {
        Produto produto = repository.findById(produtoId)
                .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado: " + produtoId));
        boolean disponivel = produto.getEstoque() >= quantidade;
        return new ProdutoDisponibilidade(
                produto.getId(),
                produto.getNome(),
                produto.getTipo(),
                produto.getPreco(),
                produto.getDescontoLaboratorio(),
                disponivel,
                produto.getEstoque());
    }

    @Transactional
    public void baixar(List<ItemBaixa> itens) {
        for (ItemBaixa item : itens) {
            Produto produto = repository.findById(item.produtoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado: " + item.produtoId()));
            int novoEstoque = produto.getEstoque() - item.quantidade();
            if (novoEstoque < 0) {
                throw new IllegalStateException("Estoque insuficiente para o produto " + produto.getId());
            }
            produto.setEstoque(novoEstoque);
            repository.save(produto);
        }
    }
}
