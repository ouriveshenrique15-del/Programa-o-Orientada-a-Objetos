package org.example;

public class CartaoCredito {
    private String numeroCartao;
    private double limiteDisponivel;
    private String titular;
    private String cvv;

    public CartaoCredito(String numeroCartao, String titular, String cvv, double limiteDisponivel) {
        this.numeroCartao = numeroCartao;
        this.titular = titular;
        this.limiteDisponivel = limiteDisponivel;
        this.cvv = cvv;
    }
    public  void alterarlimite(double valor) {
        if (valor < 0 ){
            System.out.println("------------Erro: o Limite não pode ser negativo!--------------");
        }else {
            this.limiteDisponivel = valor;
        }

    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public double getLimiteDisponivel() {
        return limiteDisponivel;
    }

    public String getTitular() {
        return titular;
    }

}


