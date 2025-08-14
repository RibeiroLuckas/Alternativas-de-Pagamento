package ExemplosDePagamento;

public class FabricaPagamento {

    public static MetodoPagamento criarPagamento(String tipo) {
        switch (tipo.toLowerCase()) {
            case "cartao":
                return new PagamentoCartaoCredito();
            case "paypal":
                return new PagamentoPaypal();
            case "pix":
                return new PagamentoPix();
            default:
                throw new IllegalArgumentException("Método de pagamento inválido.");
        }
    }
}