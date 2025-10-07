/**
 * Concrete Decorator A (Decorador Concreto A)
 * Adiciona uma nova responsabilidade (estatísticas) ao Componente.
 */
public class RelatorioComEstatisticas extends RelatorioDecorator {

    public RelatorioComEstatisticas(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        // 1. Pega o conteúdo do relatório original (ou do decorador anterior)
        String relatorioOriginal = super.gerar();
        
        // 2. Adiciona a nova funcionalidade
        String estatisticas = adicionarEstatisticas();
        
        // 3. Retorna o relatório combinado
        return relatorioOriginal + estatisticas;
    }

    private String adicionarEstatisticas() {
        // Lógica para calcular faturamento total, etc.
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Estatísticas Adicionais ---\n");
        sb.append("Faturamento Total: R$ 500,40\n");
        sb.append("Número de Pedidos: 3\n");
        return sb.toString();
    }
}