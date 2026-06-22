package com.farmacia.farmacia.web;

import com.farmacia.farmacia.domain.FaixaDesconto;
import com.farmacia.farmacia.domain.Farmacia;
import com.farmacia.farmacia.service.FarmaciaService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/farmacias")
public class FarmaciaController {

    private final FarmaciaService service;

    public FarmaciaController(FarmaciaService service) {
        this.service = service;
    }

    @PostMapping
    public Farmacia cadastrar(@RequestBody Farmacia farmacia) {
        return service.cadastrar(farmacia);
    }

    @GetMapping
    public List<Farmacia> listar() {
        return service.listar();
    }

    @PostMapping("/{id}/faixas")
    public Farmacia adicionarFaixa(@PathVariable Long id, @RequestBody FaixaDesconto faixa) {
        return service.adicionarFaixa(id, faixa);
    }

    @GetMapping("/{id}/percentual")
    public BigDecimal percentual(@PathVariable Long id, @RequestParam BigDecimal valor) {
        return service.calcularPercentual(id, valor);
    }
}
