/**
 * Fábrica Concreta 2 (Concrete Factory 2)
 * Implementa os métodos para criar a família de produtos de Boleto.
 */
public class BoletoFactory implements PagamentoFactory {
    @Override
    public Validador criarValidador() {
        return new ValidadorBoleto();
    }

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorBoleto();
    }
}