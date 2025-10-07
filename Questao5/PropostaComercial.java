/**
 * Concrete Prototype B (Protótipo Concreto B)
 * Outra implementação da operação de clonagem para um tipo diferente de documento.
 */
public class PropostaComercial extends Documento {
    private String nomeEmpresa;
    private String detalhesProjeto;

    public PropostaComercial(String nomeEmpresa, String detalhesProjeto) {
        this.nomeEmpresa = nomeEmpresa;
        this.detalhesProjeto = detalhesProjeto;
        // Valores padrão do modelo
        setCor("Azul Corporativo");
        setFonte("Calibri");
        setLogotipo("logo_empresa_padrao.png");
    }

    @Override
    public void visualizar() {
        System.out.println("--- Visualizando Proposta Comercial ---");
        System.out.println("Empresa: " + nomeEmpresa);
        System.out.println("Projeto: " + detalhesProjeto);
        System.out.println("Cor do Cabeçalho: " + getCor());
        System.out.println("Fonte do Corpo: " + getFonte());
        System.out.println("Logotipo Aplicado: " + getLogotipo());
        System.out.println("-------------------------------------\n");
    }

    @Override
    public Documento clone() {
        PropostaComercial novaProposta = new PropostaComercial(this.nomeEmpresa, this.detalhesProjeto);
        novaProposta.setCor(this.getCor());
        novaProposta.setFonte(this.getFonte());
        novaProposta.setLogotipo(this.getLogotipo());
        return novaProposta;
    }
}