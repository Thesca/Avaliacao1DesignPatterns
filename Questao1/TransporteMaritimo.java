/**
 * Produto Concreto (Concrete Product)
 * Implementa a interface Transporte para a modalidade marítima.
 * A lógica de cálculo da tarifa é baseada em uma taxa fixa de contêiner.
 */
public class TransporteMaritimo implements Transporte {

    private static final double TARIFA_FIXA_CONTAINER = 2500.00;

    @Override
    public void calcularTarifa() {
        System.out.println("--- Transporte Marítimo ---");
        System.out.println("Modalidade: Carga em Contêiner");
        System.out.printf("Tarifa Fixa: R$ %.2f%n", TARIFA_FIXA_CONTAINER);
    }
}