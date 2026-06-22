package com.farmacia.fiscal.web;

import com.farmacia.commons.dto.NotaFiscalRequest;
import com.farmacia.fiscal.domain.NotaFiscal;
import com.farmacia.fiscal.service.FiscalService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notas")
public class FiscalController {

    private final FiscalService service;

    public FiscalController(FiscalService service) {
        this.service = service;
    }

    @PostMapping
    public NotaFiscal emitir(@RequestBody NotaFiscalRequest request) {
        return service.emitir(request);
    }

    @GetMapping
    public List<NotaFiscal> listar() {
        return service.listar();
    }
}
