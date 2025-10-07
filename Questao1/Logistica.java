/**
 * Criador Abstrato (Creator)
 * Declara o método de fábrica (factory method), que retorna um objeto do tipo Transporte.
 * Esta classe não sabe qual implementação concreta de Transporte será criada.
 * A responsabilidade da criação é delegada às suas subclasses.
 */
public abstract class Logistica {

    /**
     * Este é o Factory Method. As subclasses devem sobrescrevê-lo
     * para instanciar e retornar o tipo de transporte apropriado.
     *
     * @return um objeto que implementa a interface Transporte.
     */
    public abstract Transporte criarTransporte();

    /**
     * O código cliente utiliza este método. Ele não tem conhecimento sobre o tipo
     * concreto de transporte, apenas que ele pode calcular uma tarifa.
     * A lógica de negócio principal do Criador está aqui.
     */
    public void planejarEntrega() {
        // Usa o factory method para criar um objeto Produto.
        Transporte transporte = criarTransporte();
        
        // Usa o produto criado.
        System.out.println("Planejamento de entrega iniciado.");
        transporte.calcularTarifa();
        System.out.println("Planejamento de entrega finalizado.\n");
    }
}