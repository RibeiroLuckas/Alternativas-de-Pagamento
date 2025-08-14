package ExemplosDePagamento;

public class ProcessadorPagamento {

    private MetodoPagamento metodoPagamento;

    public void definirMetodoPagamento(MetodoPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public void processarPagamento(double valor) {
        if (metodoPagamento == null) {
            System.out.println("Nenhum método de pagamento selecionado.");
        } else {
            metodoPagamento.pagar(valor);
        }
    }
}