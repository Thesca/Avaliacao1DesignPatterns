/**
 * Prototype Abstrato
 * Define a interface de clonagem. A classe implementa a interface 'Cloneable'
 * do Java para indicar que seus objetos podem ser clonados.
 * Contém os atributos comuns a todos os documentos.
 */
public abstract class Documento implements Cloneable {
    // Atributos que podem ser personalizados
    private String cor;
    private String fonte;
    private String logotipo;

    public abstract void visualizar();
    
    // O método de clonagem que as subclasses devem implementar.
    @Override
    public abstract Documento clone();

    // Getters e Setters para personalização
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getFonte() {
        return fonte;
    }

    public void setFonte(String fonte) {
        this.fonte = fonte;
    }

    public String getLogotipo() {
        return logotipo;
    }

    public void setLogotipo(String logotipo) {
        this.logotipo = logotipo;
    }
}