package simulador.modelo;

public class TCB extends Escalonavel {
    private final int tid;
    private final int pid;
    private final int demanda;
    private int restante;
    private int saldoQuantum;

    public TCB(int pid, int tid, int chegada, int prioridade, int demanda) {
        super(chegada, prioridade);
        this.pid = pid;
        this.tid = tid;
        this.demanda = demanda;
        this.restante = demanda;
    }

    public int getTid() { return tid; }
    public int getPid() { return pid; }
    @Override public int getDemanda() { return demanda; }
    @Override public int getRestante() { return restante; }
    public int getSaldoQuantum() { return saldoQuantum; }
    public void setSaldoQuantum(int saldo) { saldoQuantum = saldo; }

    public void executar(int duracao) { restante -= duracao; }

    @Override
    public void reiniciar() {
        super.reiniciar();
        restante = demanda;
        saldoQuantum = 0;
    }
}
