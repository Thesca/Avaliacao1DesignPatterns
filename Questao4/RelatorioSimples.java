/**
 * Concrete Component (Componente Concreto)
 * É a classe do objeto original ao qual adicionaremos funcionalidades.
 * Neste caso, gera o relatório mais básico.
 */
public class RelatorioSimples implements Relatorio {

    @Override
    public String gerar() {
        // Em um sistema real, aqui haveria uma consulta ao banco de dados para buscar os pedidos.
        StringBuilder sb = new StringBuilder();
        sb.append("--- Relatório de Vendas Básico ---\n");
        sb.append("Pedido #123 - Valor: R$ 150,00\n");
        sb.append("Pedido #124 - Valor: R$ 250,50\n");
        sb.append("Pedido #125 - Valor: R$ 99,90\n");
        return sb.toString();
    }
}