package com.farmacia.vendas.service;

import com.farmacia.commons.dto.DescontoRequest;
import com.farmacia.commons.dto.DescontoResponse;
import com.farmacia.commons.dto.ItemBaixa;
import com.farmacia.commons.dto.ItemDesconto;
import com.farmacia.commons.dto.ItemVendaRequest;
import com.farmacia.commons.dto.NotaFiscalRequest;
import com.farmacia.commons.dto.ProdutoDisponibilidade;
import com.farmacia.commons.dto.ReceitaRequest;
import com.farmacia.commons.dto.VendaRequest;
import com.farmacia.commons.enums.CanalVenda;
import com.farmacia.commons.enums.OrigemDesconto;
import com.farmacia.commons.enums.TipoProduto;
import com.farmacia.commons.gateway.DescontoGateway;
import com.farmacia.commons.gateway.EstoqueGateway;
import com.farmacia.commons.gateway.FiscalGateway;
import com.farmacia.commons.gateway.ReceitaGateway;
import com.farmacia.vendas.domain.ItemVenda;
import com.farmacia.vendas.domain.Venda;
import com.farmacia.vendas.domain.VendaRepository;
import com.farmacia.vendas.dto.VendaResponse;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class VendaService {

    private static final BigDecimal PERCENTUAL_COMISSAO = new BigDecimal("0.05");

    private final VendaRepository repository;
    private final EstoqueGateway estoqueGateway;
    private final DescontoGateway descontoGateway;
    private final FiscalGateway fiscalGateway;
    private final ReceitaGateway receitaGateway;

    public VendaService(VendaRepository repository, EstoqueGateway estoqueGateway,
            DescontoGateway descontoGateway, FiscalGateway fiscalGateway, ReceitaGateway receitaGateway) {
        this.repository = repository;
        this.estoqueGateway = estoqueGateway;
        this.descontoGateway = descontoGateway;
        this.fiscalGateway = fiscalGateway;
        this.receitaGateway = receitaGateway;
    }

    public VendaResponse realizar(VendaRequest request) {
        if (request.itens() == null || request.itens().isEmpty()) {
            throw new IllegalArgumentException("A venda deve conter ao menos um item");
        }

        Venda venda = new Venda();
        venda.setCanal(request.canal());
        venda.setFarmaciaId(request.farmaciaId());
        venda.setCpfNota(request.cpfNota());
        venda.setClienteId(request.clienteId());
        venda.setVendedor(request.vendedor());
        venda.setDataVenda(LocalDateTime.now());

        BigDecimal valorBruto = BigDecimal.ZERO;
        boolean possuiControlado = false;
        List<ItemDesconto> itensDesconto = new ArrayList<>();
        List<String> medicamentosControlados = new ArrayList<>();

        for (ItemVendaRequest itemRequest : request.itens()) {
            ProdutoDisponibilidade produto = estoqueGateway.consultar(itemRequest.produtoId(), itemRequest.quantidade());
            if (!produto.disponivel()) {
                throw new IllegalStateException("Estoque insuficiente para o produto " + produto.nome());
            }

            BigDecimal valorItem = produto.preco().multiply(BigDecimal.valueOf(itemRequest.quantidade()));
            valorBruto = valorBruto.add(valorItem);

            ItemVenda item = new ItemVenda();
            item.setProdutoId(produto.produtoId());
            item.setNome(produto.nome());
            item.setQuantidade(itemRequest.quantidade());
            item.setPrecoUnitario(produto.preco());
            item.setTipo(produto.tipo());
            venda.getItens().add(item);

            itensDesconto.add(new ItemDesconto(produto.produtoId(), valorItem, produto.descontoLaboratorio()));

            if (produto.tipo() == TipoProduto.MEDICAMENTO_CONTROLADO) {
                possuiControlado = true;
                medicamentosControlados.add(produto.nome());
            }
        }

        BigDecimal valorDesconto = BigDecimal.ZERO;
        OrigemDesconto origem = OrigemDesconto.NENHUM;
        if (request.clienteId() != null) {
            DescontoResponse desconto = descontoGateway.calcular(
                    new DescontoRequest(request.farmaciaId(), request.clienteId(), valorBruto, itensDesconto));
            valorDesconto = desconto.valorDesconto();
            origem = desconto.origem();
        }

        BigDecimal valorTotal = valorBruto.subtract(valorDesconto).setScale(2, RoundingMode.HALF_UP);

        BigDecimal comissao = BigDecimal.ZERO;
        if (request.canal() == CanalVenda.BALCAO && request.vendedor() != null && !request.vendedor().isBlank()) {
            comissao = valorTotal.multiply(PERCENTUAL_COMISSAO).setScale(2, RoundingMode.HALF_UP);
        }

        venda.setValorBruto(valorBruto.setScale(2, RoundingMode.HALF_UP));
        venda.setValorDesconto(valorDesconto.setScale(2, RoundingMode.HALF_UP));
        venda.setValorTotal(valorTotal);
        venda.setComissao(comissao);
        venda.setOrigemDesconto(origem);

        if (possuiControlado) {
            if (request.dadosControlado() == null) {
                throw new IllegalArgumentException("Dados do cliente sao obrigatorios para medicamentos controlados");
            }
            receitaGateway.registrar(new ReceitaRequest(
                    request.dadosControlado().cpfPaciente(),
                    request.dadosControlado().nomePaciente(),
                    request.dadosControlado().medico(),
                    request.dadosControlado().crm(),
                    medicamentosControlados));
        }

        Venda salva = repository.save(venda);

        List<ItemBaixa> baixas = venda.getItens().stream()
                .map(item -> new ItemBaixa(item.getProdutoId(), item.getQuantidade()))
                .collect(Collectors.toList());
        estoqueGateway.baixar(baixas);

        String descricao = venda.getItens().stream()
                .map(ItemVenda::getNome)
                .collect(Collectors.joining(", "));
        fiscalGateway.emitir(new NotaFiscalRequest(
                request.cpfNota(), valorTotal, descricao, possuiControlado, request.canal()));

        return new VendaResponse(salva.getId(), salva.getValorBruto(), salva.getValorDesconto(),
                salva.getValorTotal(), salva.getComissao(), salva.getOrigemDesconto());
    }

    public List<Venda> listar() {
        return repository.findAll();
    }

    public List<Venda> porPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        return repository.findByDataVendaBetween(inicio, fim);
    }
}
