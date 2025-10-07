/**
 * Produto Concreto (Concrete Product)
 * Implementa a interface Transporte para a modalidade aérea.
 * A lógica de cálculo da tarifa é baseada no peso da carga.
 */
public class TransporteAereo implements Transporte {

    private static final double TARIFA_POR_KG = 15.75;
    private double pesoKg;

    public TransporteAereo() {
        // Valor fixo para simplificar o exemplo.
        this.pesoKg = 50.5;
    }

    @Override
    public void calcularTarifa() {
        double tarifa = pesoKg * TARIFA_POR_KG;
        System.out.println("--- Transporte Aéreo ---");
        System.out.printf("Peso da Carga: %.2f kg%n", pesoKg);
        System.out.printf("Tarifa: R$ %.2f%n", tarifa);
    }
}