/**
 * Criador Concreto (Concrete Creator)
 * Sobrescreve o método de fábrica para retornar uma instância de TransporteMaritimo.
 */
public class LogisticaMaritima extends Logistica {

    @Override
    public Transporte criarTransporte() {
        return new TransporteMaritimo();
    }
}