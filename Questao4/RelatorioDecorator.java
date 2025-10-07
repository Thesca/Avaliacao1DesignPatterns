/**
 * Decorator Abstrato
 * Implementa a mesma interface do Componente que ele envolve (wraps).
 * Mantém uma referência para o objeto Componente.
 * O trabalho real de adicionar estado ou comportamento é delegado às subclasses.
 */
public abstract class RelatorioDecorator implements Relatorio {
    // Referência para o objeto "envolvido" (wrapped).
    protected Relatorio relatorioDecorado;

    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorioDecorado = relatorio;
    }

    /**
     * A implementação padrão do Decorator é delegar a chamada
     * para o objeto que ele envolve.
     */
    @Override
    public String gerar() {
        return relatorioDecorado.gerar();
    }
}