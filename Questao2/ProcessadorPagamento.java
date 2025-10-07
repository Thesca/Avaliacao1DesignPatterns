/**
 * Produto Abstrato B (Abstract Product B)
 * Define a interface para outro tipo de produto (um processador de pagamento).
 */
public interface ProcessadorPagamento {
    /**
     * Processa o pagamento após a validação.
     */
    void processar();
}