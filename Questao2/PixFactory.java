/**
 * Fábrica Concreta 3 (Concrete Factory 3)
 * Implementa os métodos para criar a família de produtos de PIX.
 */
public class PixFactory implements PagamentoFactory {
    @Override
    public Validador criarValidador() {
        return new ValidadorPix();
    }

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorPix();
    }
}