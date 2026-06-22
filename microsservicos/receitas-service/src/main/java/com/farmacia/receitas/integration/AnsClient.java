package com.farmacia.receitas.integration;

import com.farmacia.receitas.domain.Receita;

public interface AnsClient {
    String enviarCopiaReceita(Receita receita);
}
