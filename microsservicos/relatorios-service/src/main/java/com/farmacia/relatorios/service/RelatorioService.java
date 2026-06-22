package com.farmacia.relatorios.service;

import com.farmacia.relatorios.dto.ItemRanking;
import com.farmacia.relatorios.dto.ItemView;
import com.farmacia.relatorios.dto.ProdutoView;
import com.farmacia.relatorios.dto.RelatorioVendas;
import com.farmacia.relatorios.dto.VendaView;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class RelatorioService {

    private final RestClient restClient;
    private final String vendasUrl;
    private final String catalogoUrl;

    public RelatorioService(RestClient restClient,
            @Value("${farmacia.servicos.vendas-url}") String vendasUrl,
            @Value("${farmacia.servicos.catalogo-url}") String catalogoUrl) {
        this.restClient = restClient;
        this.vendasUrl = vendasUrl;
        this.catalogoUrl = catalogoUrl;
    }

    public RelatorioVendas vendasPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        List<VendaView> vendas = restClient.get()
                .uri(vendasUrl + "/vendas/periodo?inicio={inicio}&fim={fim}", inicio, fim)
                .retrieve()
                .body(new ParameterizedTypeReference<List<VendaView>>() {
                });

        BigDecimal totalFaturado = BigDecimal.ZERO;
        BigDecimal totalComissoes = BigDecimal.ZERO;
        for (VendaView venda : vendas) {
            totalFaturado = totalFaturado.add(venda.valorTotal());
            totalComissoes = totalComissoes.add(venda.comissao());
        }
        return new RelatorioVendas(inicio, fim, vendas.size(), totalFaturado, totalComissoes);
    }

    public List<ItemRanking> maisVendidos() {
        List<VendaView> vendas = restClient.get()
                .uri(vendasUrl + "/vendas")
                .retrieve()
                .body(new ParameterizedTypeReference<List<VendaView>>() {
                });

        Map<String, Integer> totais = new LinkedHashMap<>();
        for (VendaView venda : vendas) {
            for (ItemView item : venda.itens()) {
                totais.merge(item.nome(), item.quantidade(), Integer::sum);
            }
        }
        return totais.entrySet().stream()
                .map(entry -> new ItemRanking(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparingInt(ItemRanking::quantidadeTotal).reversed())
                .toList();
    }

    public List<ProdutoView> estoque() {
        return restClient.get()
                .uri(catalogoUrl + "/produtos")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ProdutoView>>() {
                });
    }
}
