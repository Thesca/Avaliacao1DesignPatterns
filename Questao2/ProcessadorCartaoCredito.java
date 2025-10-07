/**
 * Produto Concreto B1 (Concrete Product B1)
 * Implementação do Processador para Cartão de Crédito.
 */
public class ProcessadorCartaoCredito implements ProcessadorPagamento {
    @Override
    public void processar() {
        System.out.println("Conectando ao gateway de pagamento e efetuando a cobrança no cartão.");
    }
}