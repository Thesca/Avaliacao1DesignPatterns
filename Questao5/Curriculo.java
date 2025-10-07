/**
 * Concrete Prototype A (Protótipo Concreto A)
 * Implementa a operação de clonagem.
 * A clonagem envolve criar um novo objeto desta classe e copiar
 * todos os seus campos para o novo objeto.
 */
public class Curriculo extends Documento {
    private String nomeCandidato;
    private String experiencia;

    public Curriculo(String nomeCandidato, String experiencia) {
        this.nomeCandidato = nomeCandidato;
        this.experiencia = experiencia;
        // Valores padrão do modelo
        setCor("Branco");
        setFonte("Arial");
        setLogotipo("default_logo.png");
    }

    @Override
    public void visualizar() {
        System.out.println("--- Visualizando Currículo ---");
        System.out.println("Candidato: " + nomeCandidato);
        System.out.println("Experiência: " + experiencia);
        System.out.println("Cor de Fundo: " + getCor());
        System.out.println("Fonte: " + getFonte());
        System.out.println("Logotipo: " + getLogotipo());
        System.out.println("----------------------------\n");
    }

    @Override
    public Documento clone() {
        // Cria uma nova instância com os mesmos dados base
        Curriculo novoCurriculo = new Curriculo(this.nomeCandidato, this.experiencia);
        // Copia os dados personalizados (que podem ter sido alterados no protótipo)
        novoCurriculo.setCor(this.getCor());
        novoCurriculo.setFonte(this.getFonte());
        novoCurriculo.setLogotipo(this.getLogotipo());
        return novoCurriculo;
    }
}