/**
 * Cliente (Client)
 * Utiliza apenas as interfaces da fábrica abstrata e dos produtos abstratos.
 * Esta classe é configurada com uma fábrica concreta e não precisa saber
 * qual família de produtos está usando.
 */
public class PlataformaPagamentos {
    private Validador validador;
    private ProcessadorPagamento processador;

    // A plataforma é configurada com uma fábrica específica.
    public PlataformaPagamentos(PagamentoFactory factory) {
        // A fábrica é usada para criar a família de objetos.
        this.validador = factory.criarValidador();
        this.processador = factory.criarProcessador();
    }

    // O método de negócio que usa os produtos criados.
    public void realizarCobranca() {
        System.out.println("Iniciando processo de cobrança...");
        if (validador.validar()) {
            processador.processar();
            System.out.println("Cobrança finalizada com sucesso!");
        } else {
            System.out.println("Falha na validação dos dados. Cobrança cancelada.");
        }
        System.out.println("------------------------------------");
    }
}