package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        TipoCobertura cobertura = new TipoCobertura();
        cobertura.setTipo("Consulta");

        Dependente d1 = new Dependente(
                "12345678900",
                "Joao",
                LocalDate.of(2010, 5, 10),
                cobertura,
                "Filho"
        );

        System.out.printf("Mensalidade: R$ %.2f%n", d1.calcularMensalidade());

        Titular t1 = new Titular(
                "98765432100",
                "Maria",
                LocalDate.of(1980, 3, 15),
                cobertura
        );

        t1.adicionarDependente(d1);
        t1.emitirResumoContrato();

        Aposentado a1 = new Aposentado(
                "11122233300",
                "Carlos",
                LocalDate.of(1955, 7, 20),
                cobertura,
                "INSS-2024-001"
        );

        System.out.println("Mensalidade Aposentado: R$ " + a1.calcularMensalidade());
    }
}