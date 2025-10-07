/**
 * Produto Concreto A3 (Concrete Product A3)
 * Implementação do Validador para PIX.
 */
public class ValidadorPix implements Validador {
    @Override
    public boolean validar() {
        System.out.println("Validando a chave PIX e o valor da transação...");
        return true;
    }
}