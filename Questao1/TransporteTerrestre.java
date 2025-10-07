/**
 * Produto Concreto (Concrete Product)
 * Implementa a interface Transporte para a modalidade terrestre.
 * A lógica de cálculo da tarifa é específica para este tipo de transporte.
 */
public class TransporteTerrestre implements Transporte {

    private static final double TARIFA_POR_KM = 2.50;
    private int distanciaKm;

    public TransporteTerrestre() {
        // Em um sistema real, a distância viria de um banco de dados ou de uma entrada do usuário.
        // Para simplificar, usamos um valor fixo.
        this.distanciaKm = 150;
    }

    @Override
    public void calcularTarifa() {
        double tarifa = distanciaKm * TARIFA_POR_KM;
        System.out.println("--- Transporte Terrestre ---");
        System.out.printf("Distância: %d km%n", distanciaKm);
        System.out.printf("Tarifa: R$ %.2f%n", tarifa);
    }
}