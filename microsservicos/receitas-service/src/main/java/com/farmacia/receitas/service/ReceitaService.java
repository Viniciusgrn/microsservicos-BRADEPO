package com.farmacia.receitas.service;

import com.farmacia.commons.dto.ReceitaRequest;
import com.farmacia.receitas.domain.Receita;
import com.farmacia.receitas.domain.ReceitaRepository;
import com.farmacia.receitas.integration.AnsClient;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReceitaService {

    private final ReceitaRepository repository;
    private final AnsClient ansClient;

    public ReceitaService(ReceitaRepository repository, AnsClient ansClient) {
        this.repository = repository;
        this.ansClient = ansClient;
    }

    public Receita registrar(ReceitaRequest request) {
        Receita receita = new Receita();
        receita.setCpfPaciente(request.cpfPaciente());
        receita.setNomePaciente(request.nomePaciente());
        receita.setMedico(request.medico());
        receita.setCrm(request.crm());
        receita.setMedicamentos(request.medicamentos() == null ? new ArrayList<>() : new ArrayList<>(request.medicamentos()));
        receita.setDataRegistro(LocalDateTime.now());
        receita.setEnviadaAns(false);
        return repository.save(receita);
    }

    public List<Receita> listar() {
        return repository.findAll();
    }

    @Transactional
    public int enviarPendentesAns() {
        List<Receita> pendentes = repository.findByEnviadaAnsFalse();
        for (Receita receita : pendentes) {
            ansClient.enviarCopiaReceita(receita);
            receita.setEnviadaAns(true);
            repository.save(receita);
        }
        return pendentes.size();
    }
}
