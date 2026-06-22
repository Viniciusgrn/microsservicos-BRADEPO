package com.farmacia.clientes.web;

import com.farmacia.clientes.domain.Cliente;
import com.farmacia.clientes.service.ClienteService;
import com.farmacia.commons.dto.DescontoRequest;
import com.farmacia.commons.dto.DescontoResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public Cliente cadastrar(@RequestBody Cliente cliente) {
        return service.cadastrar(cliente);
    }

    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    @PostMapping("/desconto")
    public DescontoResponse calcular(@RequestBody DescontoRequest request) {
        return service.calcular(request);
    }
}
