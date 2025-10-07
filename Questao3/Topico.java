/**
 * Interface Subject (Sujeito)
 * Define a interface para anexar, desanexar e notificar os observadores.
 */
public interface Topico {
    /**
     * Adiciona um novo assinante à lista de notificações.
     * @param assinante O assinante a ser adicionado.
     */
    void inscrever(Assinante assinante);

    /**
     * Remove um assinante da lista de notificações.
     * @param assinante O assinante a ser removido.
     */
    void desinscrever(Assinante assinante);

    /**
     * Notifica todos os assinantes inscritos sobre uma mudança de estado.
     */
    void notificarAssinantes();
}