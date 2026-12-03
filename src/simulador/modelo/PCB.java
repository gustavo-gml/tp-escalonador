package simulador.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PCB extends Escalonavel {
    private final int pid;
    private final List<TCB> threads = new ArrayList<>();

    public PCB(int pid, int chegada, int prioridade) {
        super(chegada, prioridade);
        this.pid = pid;
    }

    public void adicionarThread(int tid, int chegada, int prioridade, int demanda) {
        threads.add(new TCB(pid, tid, chegada, prioridade, demanda));
    }

    public int getPid() { return pid; }
    public List<TCB> getThreads() { return Collections.unmodifiableList(threads); }

    // Somas calculadas na hora: incluem as threads futuras
    @Override
    public int getDemanda() {
        return threads.stream().mapToInt(TCB::getDemanda).sum();
    }

    @Override
    public int getRestante() {
        return threads.stream().mapToInt(TCB::getRestante).sum();
    }

    @Override
    public void reiniciar() {
        super.reiniciar();
        threads.forEach(TCB::reiniciar);
    }
}
