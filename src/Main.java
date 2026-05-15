
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        List<MeioPagamento> pagamentos = new ArrayList<>();

        pagamentos.add(new CartaoCredito());
        pagamentos.add(new Pix());
        pagamentos.add(new Boleto());

        for (MeioPagamento pagamento : pagamentos) {
            pagamento.pagar(100.0);
        }
    }
}




