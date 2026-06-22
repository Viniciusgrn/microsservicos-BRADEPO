package com.farmacia.catalogo.web;

import com.farmacia.catalogo.domain.Produto;
import com.farmacia.catalogo.service.ProdutoService;
import com.farmacia.commons.dto.BaixaEstoqueRequest;
import com.farmacia.commons.dto.ProdutoDisponibilidade;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public Produto cadastrar(@RequestBody Produto produto) {
        return service.cadastrar(produto);
    }

    @GetMapping
    public List<Produto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}/disponibilidade")
    public ProdutoDisponibilidade disponibilidade(@PathVariable Long id, @RequestParam int quantidade) {
        return service.consultar(id, quantidade);
    }

    @PostMapping("/baixa")
    public void baixar(@RequestBody BaixaEstoqueRequest request) {
        service.baixar(request.itens());
    }
}
