/**
 * Classe principal para demonstrar o padrão Decorator.
 * O cliente pode "montar" o objeto final com as funcionalidades
 * que desejar, envolvendo o componente base com um ou mais decoradores.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Começamos com o objeto base
        Relatorio relatorioSimples = new RelatorioSimples();
        System.out.println("--- GERANDO RELATÓRIO SIMPLES ---");
        System.out.println(relatorioSimples.gerar());
        System.out.println("========================================\n");

        // 2. Agora, decoramos o relatório simples com estatísticas
        Relatorio relatorioComEstatisticas = new RelatorioComEstatisticas(relatorioSimples);
        System.out.println("--- GERANDO RELATÓRIO COM ESTATÍSTICAS ---");
        System.out.println(relatorioComEstatisticas.gerar());
        System.out.println("========================================\n");

        // 3. Podemos decorar o relatório simples com a exportação PDF
        Relatorio relatorioEmPDF = new RelatorioComExportacaoPDF(relatorioSimples);
        System.out.println("--- GERANDO RELATÓRIO EM PDF ---");
        System.out.println(relatorioEmPDF.gerar());
        System.out.println("========================================\n");
        
        // 4. A grande vantagem: podemos combinar os decoradores!
        // Primeiro adicionamos estatísticas, e depois exportamos para PDF.
        Relatorio relatorioCompleto = new RelatorioComExportacaoPDF(new RelatorioComEstatisticas(relatorioSimples));
        System.out.println("--- GERANDO RELATÓRIO COMPLETO (ESTATÍSTICAS + PDF) ---");
        System.out.println(relatorioCompleto.gerar());
        System.out.println("========================================\n");
    }
}