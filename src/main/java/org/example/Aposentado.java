package org.example;

import java.time.LocalDate;

public class Aposentado extends Titular {

    private String comprovante;

    public Aposentado(String cpf, String nome, LocalDate dataDeNascimento,
                      TipoCobertura tipoCobertura, String comprovante) {
        super(cpf, nome, dataDeNascimento, tipoCobertura);

        if (comprovante == null || comprovante.isBlank()) {
            throw new IllegalArgumentException("Comprovante obrigatório.");
        }

        this.comprovante = comprovante;
    }

    @Override
    public double calcularMensalidade() {
        return calcularMensalidadeBase() * 0.80;
    }

    public String getComprovante() {
        return comprovante;
    }
}