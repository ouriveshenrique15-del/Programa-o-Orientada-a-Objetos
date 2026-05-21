package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Titular extends Beneficiario implements CalcularMensalidade {

    private List<Dependente> dependentes = new ArrayList<>();

    public Titular(String cpf, String nome, LocalDate dataDeNascimento, TipoCobertura tipoCobertura) {
        super(cpf, nome, dataDeNascimento, tipoCobertura);
    }

    public void adicionarDependente(Dependente dependente) {
        if (dependentes.size() >= 3) {
            throw new IllegalStateException("Titular já possui 3 dependentes.");
        }
        dependentes.add(dependente);
    }
@Override
    public void emitirResumoContrato() {
        double total = calcularMensalidade();
        System.out.println(" Resumo do contrato");
        System.out.println("Titular: " + getNome() + " | CPF: " + getCpf());
        System.out.printf("Mensalidade Titular: R$ %.2f%n", calcularMensalidade());
        for (int i = 0; i < dependentes.size(); i++) {
            total += dependentes.get(i).calcularMensalidade();

            System.out.printf("Mensalidade Titular: R$ %.2f%n", calcularMensalidade());

            dependentes.get(i).emitirResumoContrato();
        }
        System.out.printf("Mensalidade Titular: R$ %.2f%n", calcularMensalidade());
    }

    @Override
    public double calcularMensalidade() {
        return calcularMensalidadeBase();
    }
}