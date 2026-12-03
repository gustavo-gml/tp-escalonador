package simulador.carga;

import java.util.HashSet;
import java.util.Set;
import simulador.modelo.PCB;
import simulador.modelo.TCB;

public class ValidadorCarga {
    public static void validar(Carga carga) {
        exigir(!carga.processos().isEmpty(), "Carga sem processos");
        Set<Integer> pids = new HashSet<>();

        for (PCB p : carga.processos()) {
            String nomeP = "P" + p.getPid();
            exigir(pids.add(p.getPid()), nomeP + ": PID repetido");
            exigir(p.getChegada() >= 0, nomeP + ": chegada negativa");
            exigir(p.getPrioridade() > 0, nomeP + ": prioridade deve ser positiva");
            exigir(!p.getThreads().isEmpty(), nomeP + ": sem threads");

            Set<Integer> tids = new HashSet<>();
            for (TCB t : p.getThreads()) {
                String nomeT = nomeP + "/T" + t.getTid();
                exigir(tids.add(t.getTid()), nomeT + ": TID repetido");
                exigir(t.getChegada() >= p.getChegada(), nomeT + ": chega antes do processo");
                exigir(t.getPrioridade() > 0, nomeT + ": prioridade deve ser positiva");
                exigir(t.getDemanda() > 0, nomeT + ": demanda deve ser positiva");
            }
        }
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) throw new IllegalArgumentException(mensagem);
    }
}