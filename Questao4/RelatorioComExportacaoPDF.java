/**
 * Concrete Decorator B (Decorador Concreto B)
 * Adiciona a funcionalidade de "exportar" para PDF.
 */
public class RelatorioComExportacaoPDF extends RelatorioDecorator {

    public RelatorioComExportacaoPDF(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String gerar() {
        // 1. Pega o conteúdo do relatório que está sendo decorado
        String conteudoOriginal = super.gerar();

        // 2. "Envolve" o conteúdo original com a formatação PDF
        return exportarParaPDF(conteudoOriginal);
    }

    private String exportarParaPDF(String conteudo) {
        StringBuilder sb = new StringBuilder();
        sb.append("<<<< INÍCIO DO DOCUMENTO PDF >>>>\n\n");
        sb.append(conteudo);
        sb.append("\n<<<< FIM DO DOCUMENTO PDF >>>>\n");
        return sb.toString();
    }
}