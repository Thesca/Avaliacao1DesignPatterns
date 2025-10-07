/**
 * Classe principal para demonstrar o padrão Factory Method.
 * O código cliente escolhe qual fábrica (tipo de logística) usar.
 * A partir daí, ele interage apenas com a classe abstrata Logistica
 * e a interface Transporte, sem conhecer os detalhes de implementação.
 */
public class Main {
    
    public static void main(String[] args) {
        // A lógica de decisão de qual fábrica usar estaria aqui.
        // Poderia ser baseada em entrada do usuário, configuração, etc.
        String tipoLogistica = "Aerea"; // Mude para "Terrestre" ou "Maritima" para testar

        Logistica logistica;

        if (tipoLogistica.equalsIgnoreCase("Terrestre")) {
            logistica = new LogisticaTerrestre();
        } else if (tipoLogistica.equalsIgnoreCase("Aerea")) {
            logistica = new LogisticaAerea();
        } else if (tipoLogistica.equalsIgnoreCase("Maritima")) {
            logistica = new LogisticaMaritima();
        } else {
            throw new IllegalArgumentException("Tipo de logística desconhecido.");
        }

        // O código cliente chama o método da fábrica, que por sua vez
        // chama o método de fábrica para obter o produto e usá-lo.
        // Note que o cliente não sabe qual tipo de transporte está sendo realmente usado.
        logistica.planejarEntrega();

        // Exemplo com outro tipo de logística
        logistica = new LogisticaTerrestre();
        logistica.planejarEntrega();
    }
}