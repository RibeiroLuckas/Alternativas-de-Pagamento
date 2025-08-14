package ExemplosDePagamento;

public class PagamentoPix implements MetodoPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagando R$" + valor + " via Pix.");
    }
}