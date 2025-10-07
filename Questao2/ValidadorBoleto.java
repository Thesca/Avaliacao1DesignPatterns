/**
 * Produto Concreto A2 (Concrete Product A2)
 * Implementação do Validador para Boleto Bancário.
 */
public class ValidadorBoleto implements Validador {
    @Override
    public boolean validar() {
        System.out.println("Validando linha digitável e data de vencimento do boleto...");
        return true;
    }
}