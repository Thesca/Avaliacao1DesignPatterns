/**
 * Criador Concreto (Concrete Creator)
 * Sobrescreve o método de fábrica para retornar uma instância de TransporteAereo.
 */
public class LogisticaAerea extends Logistica {

    @Override
    public Transporte criarTransporte() {
        return new TransporteAereo();
    }
}