package simulador.simulacao;

// PID e TID nulos indicam CPU ociosa
public record Intervalo(int inicio, int fim, Integer pid, Integer tid) {
    public int duracao() { return fim - inicio; }
    public boolean ocioso() { return pid == null; }
}