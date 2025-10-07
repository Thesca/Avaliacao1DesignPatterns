/**
 * Interface Produto (Product)
 * Define a interface para os objetos que o método fábrica cria.
 * Todos os tipos de transporte devem implementar esta interface para garantir
 * que possuam o método calcularTarifa().
 */
public interface Transporte {
    /**
     * Calcula e exibe a tarifa com base nas regras específicas de cada tipo de transporte.
     */
    void calcularTarifa();
}