public class CartaoCredito implements MeioPagamento{
    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$ " + valor + "com Cartao de Credito.");
    }

    @Override
    public String tipo() {
        return "";
    }
}
