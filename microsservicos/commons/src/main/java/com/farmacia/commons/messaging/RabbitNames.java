package com.farmacia.commons.messaging;

public final class RabbitNames {

    public static final String EXCHANGE = "farmacia.exchange";

    public static final String RK_ESTOQUE_DISPONIBILIDADE = "estoque.disponibilidade";
    public static final String RK_ESTOQUE_BAIXA = "estoque.baixa";
    public static final String RK_DESCONTO_CALCULAR = "desconto.calcular";
    public static final String RK_FISCAL_EMITIR = "fiscal.emitir";
    public static final String RK_RECEITA_REGISTRAR = "receita.registrar";
    public static final String RK_FARMACIA_PERCENTUAL = "farmacia.percentual";

    public static final String Q_ESTOQUE_DISPONIBILIDADE = "catalogo.disponibilidade";
    public static final String Q_ESTOQUE_BAIXA = "catalogo.baixa";
    public static final String Q_DESCONTO_CALCULAR = "clientes.desconto";
    public static final String Q_FISCAL_EMITIR = "fiscal.emitir";
    public static final String Q_RECEITA_REGISTRAR = "receitas.registrar";
    public static final String Q_FARMACIA_PERCENTUAL = "farmacia.percentual";

    private RabbitNames() {
    }
}
