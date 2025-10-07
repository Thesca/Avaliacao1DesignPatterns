import java.util.HashMap;
import java.util.Map;

/**
 * Registry (Gerenciador de Protótipos)
 * Esta classe armazena um conjunto de protótipos pré-construídos.
 * Quando um cliente pede por um documento, o registry encontra o protótipo
 * correspondente, o clona e retorna a nova cópia.
 */
public class DocumentoRegistry {
    private Map<String, Documento> prototipos = new HashMap<>();

    public DocumentoRegistry() {
        carregarModelos();
    }

    /**
     * Retorna um clone do protótipo solicitado.
     * @param chave A chave que identifica o modelo.
     * @return Um novo objeto, cópia do protótipo.
     */
    public Documento criarDocumento(String chave) {
        Documento prototipo = prototipos.get(chave);
        if (prototipo != null) {
            return prototipo.clone();
        }
        return null;
    }

    // Inicializa o registry com os modelos padrão.
    private void carregarModelos() {
        Curriculo curriculoModelo = new Curriculo("Modelo Candidato", "Experiência Modelo");
        PropostaComercial propostaModelo = new PropostaComercial("Modelo Empresa", "Projeto Modelo");

        prototipos.put("curriculo", curriculoModelo);
        prototipos.put("proposta", propostaModelo);
    }
}