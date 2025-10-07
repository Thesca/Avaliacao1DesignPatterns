/**
 * Produto Abstrato A (Abstract Product A)
 * Define a interface para um tipo de produto (neste caso, um validador).
 * Cada meio de pagamento terá sua própria implementação de validação.
 */
public interface Validador {
    /**
     * Realiza a validação dos dados de pagamento.
     * @return true se os dados são válidos, false caso contrário.
     */
    boolean validar();
}