/**
 * Criador Concreto (Concrete Creator)
 * Sobrescreve o método de fábrica para retornar uma instância de TransporteTerrestre.
 * Cada criador concreto corresponde a um produto concreto.
 */
public class LogisticaTerrestre extends Logistica {

    @Override
    public Transporte criarTransporte() {
        // Retorna o produto concreto específico para esta fábrica.
        return new TransporteTerrestre();
    }
}