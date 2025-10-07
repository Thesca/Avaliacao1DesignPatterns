/**
 * Produto Concreto A1 (Concrete Product A1)
 * Implementação do Validador para Cartão de Crédito.
 */
public class ValidadorCartaoCredito implements Validador {
    @Override
    public boolean validar() {
        System.out.println("Validando número do cartão, data de validade e CVV...");
        // Lógica de validação complexa aqui.
        return true;
    }
}