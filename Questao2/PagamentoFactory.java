/**
 * Fábrica Abstrata (Abstract Factory)
 * Declara um conjunto de métodos para criar os produtos abstratos.
 * A fábrica não especifica quais produtos concretos serão criados.
 */
public interface PagamentoFactory {
    Validador criarValidador();
    ProcessadorPagamento criarProcessador();
}