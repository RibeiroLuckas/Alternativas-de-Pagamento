package ExemplosDePagamento;

public class Principal {
    public static void main(String[] args) {
        ProcessadorPagamento processador = new ProcessadorPagamento();

        // Criar métodos de pagamento via fábrica
        MetodoPagamento cartao = FabricaPagamento.criarPagamento("cartao");
        MetodoPagamento paypal = FabricaPagamento.criarPagamento("paypal");
        MetodoPagamento pix = FabricaPagamento.criarPagamento("pix");

        // Processar pagamentos usando Strategy
        processador.definirMetodoPagamento(cartao);
        processador.processarPagamento(150.0);

        processador.definirMetodoPagamento(paypal);
        processador.processarPagamento(250.0);

        processador.definirMetodoPagamento(pix);
        processador.processarPagamento(50.0);
    }
}
