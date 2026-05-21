package org.example;

import java.time.LocalDate;

public class Dependente extends Beneficiario implements CalcularMensalidade {

    private String parentesco;

    public Dependente(String cpf,
                      String nome,
                      LocalDate dataDeNascimento,
                      TipoCobertura tipoCobertura,
                      String parentesco) {

        super(cpf, nome, dataDeNascimento, tipoCobertura);

        if (getIdade() > 24) {
            throw new IllegalArgumentException("Dependente não pode ter mais de 24 anos.");
        }

        this.parentesco = parentesco;
    }

    @Override
    public double calcularMensalidade() {
        return calcularMensalidadeBase() * 0.70;
    }

    @Override
    public void emitirResumoContrato() {
            double total = calcularMensalidade();
            System.out.println("Titular: " + getNome() + " | CPF: " + getCpf());
    }

    public String getParentesco() { return parentesco; }

}
