package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

CartaoCredito cartao = new CartaoCredito("12345", "Henrique", "123", 5000);
ProcessadorPagamento pagamento = new ProcessadorPagamento(cartao);

pagamento.executarVenda(2000);
pagamento.executarVenda(4000);
    }
}
