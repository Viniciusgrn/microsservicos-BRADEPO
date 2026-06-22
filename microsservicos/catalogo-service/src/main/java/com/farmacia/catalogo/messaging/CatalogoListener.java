package com.farmacia.catalogo.messaging;

import com.farmacia.catalogo.service.ProdutoService;
import com.farmacia.commons.dto.BaixaEstoqueRequest;
import com.farmacia.commons.dto.ConsultaDisponibilidade;
import com.farmacia.commons.dto.ProdutoDisponibilidade;
import com.farmacia.commons.messaging.RabbitNames;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class CatalogoListener {

    private final ProdutoService service;

    public CatalogoListener(ProdutoService service) {
        this.service = service;
    }

    @RabbitListener(queues = RabbitNames.Q_ESTOQUE_DISPONIBILIDADE)
    public ProdutoDisponibilidade consultar(ConsultaDisponibilidade consulta) {
        return service.consultar(consulta.produtoId(), consulta.quantidade());
    }

    @RabbitListener(queues = RabbitNames.Q_ESTOQUE_BAIXA)
    public void baixar(BaixaEstoqueRequest request) {
        service.baixar(request.itens());
    }
}
