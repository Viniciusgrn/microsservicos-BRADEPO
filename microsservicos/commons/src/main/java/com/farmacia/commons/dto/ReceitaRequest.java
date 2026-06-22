package com.farmacia.commons.dto;

import java.util.List;

public record ReceitaRequest(
        String cpfPaciente,
        String nomePaciente,
        String medico,
        String crm,
        List<String> medicamentos) {
}
