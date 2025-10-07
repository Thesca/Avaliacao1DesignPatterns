/**
 * Ponto de entrada da aplicação.
 * Demonstra como o cliente pode ser configurado com diferentes fábricas
 * para processar diferentes tipos de pagamento.
 */
public class Main {
    public static void main(String[] args) {
        // Simula a configuração do sistema para um tipo de pagamento.
        String meioDePagamento = "PIX"; // Mude para "Boleto" ou "CartaoCredito" para testar

        PagamentoFactory factory;

        if (meioDePagamento.equalsIgnoreCase("CartaoCredito")) {
            factory = new CartaoCreditoFactory();
        } else if (meioDePagamento.equalsIgnoreCase("Boleto")) {
            factory = new BoletoFactory();
        } else if (meioDePagamento.equalsIgnoreCase("PIX")) {
            factory = new PixFactory();
        } else {
            throw new IllegalArgumentException("Meio de pagamento desconhecido.");
        }

        // O cliente (PlataformaPagamentos) é criado com a fábrica selecionada.
        PlataformaPagamentos plataforma = new PlataformaPagamentos(factory);

        // O cliente executa sua lógica de negócio, sem saber os detalhes concretos.
        plataforma.realizarCobranca();

        // Exemplo com outra configuração
        PlataformaPagamentos plataformaBoleto = new PlataformaPagamentos(new BoletoFactory());
        plataformaBoleto.realizarCobranca();
    }
}