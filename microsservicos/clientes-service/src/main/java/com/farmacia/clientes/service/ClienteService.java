package com.farmacia.clientes.service;

import com.farmacia.clientes.domain.Cliente;
import com.farmacia.clientes.domain.ClienteRepository;
import com.farmacia.commons.dto.DescontoRequest;
import com.farmacia.commons.dto.DescontoResponse;
import com.farmacia.commons.dto.ItemDesconto;
import com.farmacia.commons.enums.OrigemDesconto;
import com.farmacia.commons.gateway.FarmaciaGateway;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    private static final BigDecimal PERCENTUAL_CONVENIO = new BigDecimal("0.15");

    private final ClienteRepository repository;
    private final FarmaciaGateway farmaciaGateway;

    public ClienteService(ClienteRepository repository, FarmaciaGateway farmaciaGateway) {
        this.repository = repository;
        this.farmaciaGateway = farmaciaGateway;
    }

    public Cliente cadastrar(Cliente cliente) {
        return repository.save(cliente);
    }

    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Transactional
    public DescontoResponse calcular(DescontoRequest request) {
        Cliente cliente = repository.findById(request.clienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente nao encontrado: " + request.clienteId()));

        BigDecimal progressivo = percentualProgressivo(request.farmaciaId(), cliente.getTotalComprado());
        OrigemDesconto origem = OrigemDesconto.PROGRESSIVO;
        BigDecimal melhor = progressivo;

        BigDecimal laboratorio = maiorDescontoLaboratorio(request.itens());
        if (laboratorio.compareTo(melhor) > 0) {
            melhor = laboratorio;
            origem = OrigemDesconto.LABORATORIO;
        }

        if (isIdoso(cliente) && cliente.isConvenio() && PERCENTUAL_CONVENIO.compareTo(melhor) > 0) {
            melhor = PERCENTUAL_CONVENIO;
            origem = OrigemDesconto.CONVENIO;
        }

        if (melhor.signum() == 0) {
            origem = OrigemDesconto.NENHUM;
        }

        BigDecimal valorDesconto = request.valorBruto().multiply(melhor).setScale(2, RoundingMode.HALF_UP);

        cliente.setTotalComprado(cliente.getTotalComprado().add(request.valorBruto()));
        repository.save(cliente);

        return new DescontoResponse(melhor, valorDesconto, origem);
    }

    private BigDecimal percentualProgressivo(Long farmaciaId, BigDecimal totalComprado) {
        if (farmaciaId == null) {
            return BigDecimal.ZERO;
        }
        BigDecimal percentual = farmaciaGateway.percentualProgressivo(farmaciaId, totalComprado);
        return percentual == null ? BigDecimal.ZERO : percentual;
    }

    private BigDecimal maiorDescontoLaboratorio(List<ItemDesconto> itens) {
        BigDecimal maior = BigDecimal.ZERO;
        if (itens == null) {
            return maior;
        }
        for (ItemDesconto item : itens) {
            if (item.descontoLaboratorio() != null && item.descontoLaboratorio().compareTo(maior) > 0) {
                maior = item.descontoLaboratorio();
            }
        }
        return maior;
    }

    private boolean isIdoso(Cliente cliente) {
        if (cliente.getDataNascimento() == null) {
            return false;
        }
        return Period.between(cliente.getDataNascimento(), LocalDate.now()).getYears() >= 60;
    }
}
