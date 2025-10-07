/**
 * Classe principal para demonstrar o padrão Observer.
 * Cria os sujeitos (tópicos) e os observadores (leitores),
 * estabelece as assinaturas e simula a publicação de notícias.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Criar os Sujeitos (Tópicos)
        TopicoNoticias topicoEsportes = new TopicoNoticias("Esportes");
        TopicoNoticias topicoTecnologia = new TopicoNoticias("Tecnologia");
        TopicoNoticias topicoPolitica = new TopicoNoticias("Política");

        // 2. Criar os Observadores (Leitores)
        Leitor leitorJoao = new Leitor("João");
        Leitor leitorMaria = new Leitor("Maria");
        Leitor leitorPedro = new Leitor("Pedro");

        System.out.println("--- Fase de Inscrições ---");

        // 3. Inscrever os leitores nos tópicos de interesse
        topicoEsportes.inscrever(leitorJoao);
        topicoEsportes.inscrever(leitorPedro);

        topicoTecnologia.inscrever(leitorMaria);
        topicoTecnologia.inscrever(leitorPedro); // Pedro se interessa por Esportes e Tecnologia

        topicoPolitica.inscrever(leitorMaria); // Maria se interessa por Tecnologia e Política

        System.out.println("\n--- Fase de Publicações ---");

        // 4. Publicar notícias e observar as notificações
        topicoEsportes.publicarNovaNoticia("Brasil vence a final da Copa do Mundo!");
        // Apenas João e Pedro devem ser notificados.

        topicoTecnologia.publicarNovaNoticia("Lançado novo processador quântico.");
        // Apenas Maria e Pedro devem ser notificados.

        System.out.println("\n--- Fase de Cancelamento de Inscrição ---");
        topicoEsportes.desinscrever(leitorPedro);

        // 5. Publicar nova notícia após cancelamento
        topicoEsportes.publicarNovaNoticia("Time local anuncia nova contratação.");
        // Agora, apenas João deve ser notificado sobre esportes.
    }
}