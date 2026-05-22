package org.example;

import java.time.LocalDate;
import java.time.Period;
public abstract class Beneficiario  {
    private String cpf;
    private String nome;
    private LocalDate dataDeNascimento;
    private TipoCobertura tipoCobertura;

    public Beneficiario(String cpf, String nome, LocalDate dataDeNascimento, TipoCobertura tipoCobertura){
        this.cpf = cpf;
        this.nome = nome;
        this.dataDeNascimento = dataDeNascimento;
        this.tipoCobertura = tipoCobertura;
    }

    public int getIdade() {
        return Period.between(dataDeNascimento,
                LocalDate.now()).getYears();
    }

    public double calcularMensalidadeBase() {

        int idade = getIdade();

        if (idade <= 18) {
            return 180.00;
        }
        if (idade <= 59) {
            return  280.00;
        }
        return 450.00;
    }
    public abstract double calcularMensalidade();

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataDeNascimento() {
        return dataDeNascimento;
    }

    public TipoCobertura getTipoCobertura() {
        return tipoCobertura;
    }

    public abstract void emitirResumoContrato();

}

