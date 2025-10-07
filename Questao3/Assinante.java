/**
 * Interface Observer (Observador)
 * Define o método de atualização que será chamado pelo Sujeito
 * quando seu estado mudar.
 */
public interface Assinante {
    /**
     * Método chamado pelo Tópico para notificar o assinante sobre uma nova notícia.
     * @param nomeTopico O nome do tópico que publicou a notícia.
     * @param tituloNoticia O título da nova notícia.
     */
    void atualizar(String nomeTopico, String tituloNoticia);
}