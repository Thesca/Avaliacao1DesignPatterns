/**
 * Interface Component (Componente)
 * Define a interface para os objetos que podem ter responsabilidades
 * adicionadas dinamicamente.
 */
public interface Relatorio {
    /**
     * Gera o conteúdo do relatório.
     * @return uma String com o conteúdo do relatório.
     */
    String gerar();
}