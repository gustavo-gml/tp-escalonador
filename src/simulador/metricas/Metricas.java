package simulador.metricas;

public record Metricas(
    Medias processos, Medias threads,
    int duracao, int ocupado, int ocioso, double utilizacao,
    double vazaoProcessos, double vazaoThreads,
    int trocasProcesso, int trocasThread) {

    public record Medias(double resposta, double espera, double retorno) {}
}