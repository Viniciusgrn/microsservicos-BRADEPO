package com.farmacia.modelo;

public class Receita {

    private final String cpfPaciente;
    private final String medicamento;
    private final String medico;
    private final long dataEmissao;

    public Receita(String cpfPaciente, String medicamento, String medico) {
        this.cpfPaciente = cpfPaciente;
        this.medicamento = medicamento;
        this.medico = medico;
        this.dataEmissao = System.currentTimeMillis();
    }

    public String getCpfPaciente() {
        return cpfPaciente;
    }

    public String getMedicamento() {
        return medicamento;
    }

    public String getMedico() {
        return medico;
    }

    public long getDataEmissao() {
        return dataEmissao;
    }

    public String paraMensagem() {
        return "REC|Paciente:" + cpfPaciente
                + "|Medicamento:" + medicamento
                + "|Medico:" + medico
                + "|Data:" + dataEmissao;
    }
}
