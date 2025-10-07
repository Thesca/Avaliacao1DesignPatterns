/**
 * Concrete Observer (Observador Concreto)
 * Implementa a interface Assinante e armazena o estado que precisa
 * para reagir às notificações.
 */
public class Leitor implements Assinante {
    private String nome;

    public Leitor(String nome) {
        this.nome = nome;
    }

    /**
     * Ação a ser tomada quando uma notificação é recebida.
     * Neste caso, simplesmente exibe a notícia no console.
     */
    @Override
    public void atualizar(String nomeTopico, String tituloNoticia) {
        System.out.printf(">>> Notificação para %s: Nova notícia no tópico '%s': \"%s\"%n",
                this.nome, nomeTopico, tituloNoticia);
    }

    public String getNome() {
        return nome;
    }
}