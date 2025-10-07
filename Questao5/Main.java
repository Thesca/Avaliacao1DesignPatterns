/**
 * Ponto de entrada que demonstra o uso do padrão Prototype.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Inicializa o gerenciador de protótipos
        DocumentoRegistry registry = new DocumentoRegistry();

        // 2. Cliente 1 (Ana) precisa de um currículo. Ela pega uma cópia do modelo.
        System.out.println("--- Criando documento para Ana ---");
        Documento curriculoAna = registry.criarDocumento("curriculo");

        // 3. Ana personaliza a SUA cópia.
        if (curriculoAna != null) {
            curriculoAna.setCor("Lilás");
            curriculoAna.setLogotipo("ana_logo.png");
            // Note que os dados específicos (nome, experiência) precisariam ser alterados.
            // Para simplificar, estamos focando na personalização de design.
            curriculoAna.visualizar();
        }

        // 4. Cliente 2 (Carlos) precisa de um currículo. Ele pega OUTRA cópia do MESMO modelo.
        System.out.println("--- Criando documento para Carlos ---");
        Documento curriculoCarlos = registry.criarDocumento("curriculo");

        // 5. Carlos personaliza a SUA cópia de forma diferente.
        if (curriculoCarlos != null) {
            curriculoCarlos.setFonte("Times New Roman");
            curriculoCarlos.setCor("Cinza");
            curriculoCarlos.visualizar();
        }

        // 6. Cliente 3 (Empresa XYZ) precisa de uma proposta.
        System.out.println("--- Criando proposta para Empresa XYZ ---");
        Documento propostaXYZ = registry.criarDocumento("proposta");

        if (propostaXYZ != null) {
            propostaXYZ.setLogotipo("logo_xyz.png");
            propostaXYZ.visualizar();
        }
        
        // Verificando que as cópias são independentes
        System.out.println("Ana e Carlos usaram o mesmo modelo, mas suas cópias são objetos diferentes:");
        System.out.println("Hash do currículo de Ana: " + curriculoAna.hashCode());
        System.out.println("Hash do currículo de Carlos: " + curriculoCarlos.hashCode());
    }
}