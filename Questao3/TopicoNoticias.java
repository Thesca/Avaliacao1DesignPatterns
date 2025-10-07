import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Subject (Sujeito Concreto)
 * Armazena o estado de interesse dos Observadores e gerencia a lista de assinantes.
 * Notifica os assinantes quando seu estado muda.
 */
public class TopicoNoticias implements Topico {
    private List<Assinante> assinantes;
    private String nome;
    private String ultimaNoticia;

    public TopicoNoticias(String nome) {
        this.nome = nome;
        this.assinantes = new ArrayList<>();
    }

    @Override
    public void inscrever(Assinante assinante) {
        this.assinantes.add(assinante);
        System.out.printf("'%s' se inscreveu no tópico '%s'.%n", ((Leitor) assinante).getNome(), this.nome);
    }

    @Override
    public void desinscrever(Assinante assinante) {
        this.assinantes.remove(assinante);
        System.out.printf("'%s' cancelou a inscrição do tópico '%s'.%n", ((Leitor) assinante).getNome(), this.nome);
    }

    @Override
    public void notificarAssinantes() {
        // Itera sobre a lista de assinantes e chama o método de atualização de cada um.
        for (Assinante assinante : this.assinantes) {
            assinante.atualizar(this.nome, this.ultimaNoticia);
        }
    }

    /**
     * Método que simula a publicação de uma nova notícia.
     * A mudança de estado do Sujeito acontece aqui, e a notificação é disparada.
     * @param titulo O título da nova notícia.
     */
    public void publicarNovaNoticia(String titulo) {
        this.ultimaNoticia = titulo;
        System.out.printf("%n** Nova Publicação em '%s' **%n", this.nome);
        // Após mudar seu estado, o tópico notifica todos os seus dependentes.
        notificarAssinantes();
    }
}