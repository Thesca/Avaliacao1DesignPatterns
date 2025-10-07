/**
 * Produto Concreto B2 (Concrete Product B2)
 * Implementação do Processador para Boleto Bancário.
 */
public class ProcessadorBoleto implements ProcessadorPagamento {
    @Override
    public void processar() {
        System.out.println("Registrando o boleto no sistema bancário e aguardando compensação.");
    }
}