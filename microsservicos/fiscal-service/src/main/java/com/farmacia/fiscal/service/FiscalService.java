package com.farmacia.fiscal.service;

import com.farmacia.commons.dto.NotaFiscalRequest;
import com.farmacia.fiscal.domain.NotaFiscal;
import com.farmacia.fiscal.domain.NotaFiscalRepository;
import com.farmacia.fiscal.integration.SefazClient;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class FiscalService {

    private final NotaFiscalRepository repository;
    private final SefazClient sefazClient;

    public FiscalService(NotaFiscalRepository repository, SefazClient sefazClient) {
        this.repository = repository;
        this.sefazClient = sefazClient;
    }

    public NotaFiscal emitir(NotaFiscalRequest request) {
        NotaFiscal nota = new NotaFiscal();
        nota.setCpf(request.cpf());
        nota.setValorTotal(request.valorTotal());
        nota.setDescricao(request.descricao());
        nota.setControlado(request.controlado());
        nota.setCanal(request.canal());
        nota.setChave(UUID.randomUUID().toString());
        nota.setDataEmissao(LocalDateTime.now());
        nota.setProtocolo(sefazClient.enviarNotaFiscal(nota));
        return repository.save(nota);
    }

    public List<NotaFiscal> listar() {
        return repository.findAll();
    }
}
