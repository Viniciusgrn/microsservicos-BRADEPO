package com.farmacia.relatorios.web;

import com.farmacia.relatorios.dto.ItemRanking;
import com.farmacia.relatorios.dto.ProdutoView;
import com.farmacia.relatorios.dto.RelatorioVendas;
import com.farmacia.relatorios.service.RelatorioService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relatorios")
public class RelatorioController {

    private final RelatorioService service;

    public RelatorioController(RelatorioService service) {
        this.service = service;
    }

    @GetMapping("/vendas")
    public RelatorioVendas vendas(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim) {
        return service.vendasPorPeriodo(inicio, fim);
    }

    @GetMapping("/mais-vendidos")
    public List<ItemRanking> maisVendidos() {
        return service.maisVendidos();
    }

    @GetMapping("/estoque")
    public List<ProdutoView> estoque() {
        return service.estoque();
    }
}
