package com.farmacia.vendas.gateway.rabbit;

import com.farmacia.commons.dto.BaixaEstoqueRequest;
import com.farmacia.commons.dto.ConsultaDisponibilidade;
import com.farmacia.commons.dto.ItemBaixa;
import com.farmacia.commons.dto.ProdutoDisponibilidade;
import com.farmacia.commons.gateway.EstoqueGateway;
import com.farmacia.commons.messaging.RabbitNames;
import java.util.List;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

@Component
@Profile("rabbit")
public class RabbitEstoqueGateway implements EstoqueGateway {

    private final RabbitTemplate rabbitTemplate;

    public RabbitEstoqueGateway(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public ProdutoDisponibilidade consultar(Long produtoId, int quantidade) {
        return rabbitTemplate.convertSendAndReceiveAsType(
                RabbitNames.EXCHANGE,
                RabbitNames.RK_ESTOQUE_DISPONIBILIDADE,
                new ConsultaDisponibilidade(produtoId, quantidade),
                new ParameterizedTypeReference<ProdutoDisponibilidade>() {
                });
    }

    @Override
    public void baixar(List<ItemBaixa> itens) {
        rabbitTemplate.convertAndSend(
                RabbitNames.EXCHANGE,
                RabbitNames.RK_ESTOQUE_BAIXA,
                new BaixaEstoqueRequest(itens));
    }
}
