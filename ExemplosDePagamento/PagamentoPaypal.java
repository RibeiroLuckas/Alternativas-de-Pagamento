package ExemplosDePagamento;

public class PagamentoPaypal implements MetodoPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$" + valor + " via PayPal.");
    }
}