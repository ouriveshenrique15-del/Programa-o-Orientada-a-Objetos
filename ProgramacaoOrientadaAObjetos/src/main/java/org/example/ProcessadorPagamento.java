package org.example;

public class ProcessadorPagamento {
     CartaoCredito cartao;
    public ProcessadorPagamento( CartaoCredito cartao){
        this.cartao = cartao;
    }
    public void executarVenda(double valor){
        if (valor <= cartao.getLimiteDisponivel()) {
            cartao.alterarlimite(cartao.getLimiteDisponivel() - valor);
            System.out.println("Venda aprovada! Valor: R$" + valor);
            System.out.println("Limite restante: R$" + cartao.getLimiteDisponivel());
        }else{
            System.out.println("Transação Negada! Limite insuficiente. ");
            System.out.println("Limite disponivel: R$" + cartao.getLimiteDisponivel());
        }

    }
    public  void estornaVenda (double valor) {
        cartao.alterarlimite(cartao.getLimiteDisponivel() + valor);
        System.out.println("Estorno realizado! Valor devolvido: R$" + valor);
        System.out.println("Limite atual" + cartao.getLimiteDisponivel());
    }
}
