package ExemplosDePagamento;

public class PagamentoCartaoCredito implements MetodoPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$" + valor + " com cartão de crédito.");
    }
}