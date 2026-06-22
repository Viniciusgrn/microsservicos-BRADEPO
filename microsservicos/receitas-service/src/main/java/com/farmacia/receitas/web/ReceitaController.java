package com.farmacia.receitas.web;

import com.farmacia.commons.dto.ReceitaRequest;
import com.farmacia.receitas.domain.Receita;
import com.farmacia.receitas.service.ReceitaService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/receitas")
public class ReceitaController {

    private final ReceitaService service;

    public ReceitaController(ReceitaService service) {
        this.service = service;
    }

    @PostMapping
    public Receita registrar(@RequestBody ReceitaRequest request) {
        return service.registrar(request);
    }

    @GetMapping
    public List<Receita> listar() {
        return service.listar();
    }
}
