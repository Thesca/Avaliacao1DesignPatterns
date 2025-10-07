/**
 * Fábrica Concreta 1 (Concrete Factory 1)
 * Implementa os métodos da fábrica abstrata para criar uma família de produtos
 * concretos (ValidadorCartaoCredito e ProcessadorCartaoCredito).
 */
public class CartaoCreditoFactory implements PagamentoFactory {
    @Override
    public Validador criarValidador() {
        return new ValidadorCartaoCredito();
    }

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorCartaoCredito();
    }
}