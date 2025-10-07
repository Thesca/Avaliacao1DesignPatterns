/**
 * Produto Concreto B3 (Concrete Product B3)
 * Implementação do Processador para PIX.
 */
public class ProcessadorPix implements ProcessadorPagamento {
    @Override
    public void processar() {
        System.out.println("Gerando QR Code e aguardando confirmação do pagamento instantâneo.");
    }
}