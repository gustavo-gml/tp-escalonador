package simulador.simulacao;

public record EventoQuantum(int instante, Nivel nivel, int pid, int tid) {
    public enum Nivel { PROCESSO, THREAD }
}