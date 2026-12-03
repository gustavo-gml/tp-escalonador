package simulador.modelo;

public abstract class Escalonavel {
    private final int chegada;
    private final int prioridade;
    private Estado estado;
    private Integer primeiraExecucao; // null == ainda não ocorreu
    private Integer conclusao;        // null == ainda não ocorreu
    private int espera;

    protected Escalonavel(int chegada, int prioridade) {
        this.chegada = chegada;
        this.prioridade = prioridade;
        this.estado = Estado.INDISPONIVEL;
    }

    public abstract int getDemanda();
    public abstract int getRestante();

    public int getChegada() { return chegada; }
    public int getPrioridade() { return prioridade; }
    public Estado getEstado() { return estado; }
    public Integer getPrimeiraExecucao() { return primeiraExecucao; }
    public Integer getConclusao() { return conclusao; }
    public int getEspera() { return espera; }

    public void setEstado(Estado estado) { this.estado = estado; }

    public void registrarExecucao(int instante) {
        if (primeiraExecucao == null) primeiraExecucao = instante;
    }

    public void concluir(int instante) {
        estado = Estado.CONCLUIDO;
        conclusao = instante;
    }

    public void acumularEspera(int duracao) { espera += duracao; }

    public void reiniciar() {
        estado = Estado.INDISPONIVEL;
        primeiraExecucao = null;
        conclusao = null;
        espera = 0;
    }
}
