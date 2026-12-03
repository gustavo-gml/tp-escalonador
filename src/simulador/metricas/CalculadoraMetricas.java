package simulador.metricas;

import java.util.List;
import simulador.modelo.Escalonavel;
import simulador.modelo.PCB;
import simulador.modelo.TCB;
import simulador.simulacao.Intervalo;
import simulador.simulacao.Resultado;

public class CalculadoraMetricas {
    public static int resposta(Escalonavel e) {
        return e.getPrimeiraExecucao() - e.getChegada();
    }

    public static int retorno(Escalonavel e) {
        return e.getConclusao() - e.getChegada();
    }

    public static Metricas calcular(Resultado r) {
        List<PCB> processos = r.carga().processos();
        List<TCB> threads = processos.stream()
            .flatMap(p -> p.getThreads().stream()).toList();

        int duracao = 0, ocupado = 0, ocioso = 0;
        int trocasProcesso = 0, trocasThread = 0;
        Intervalo anterior = null;

        for (Intervalo i : r.intervalos()) {
            duracao = Math.max(duracao, i.fim());
            if (i.ocioso()) {
                ocioso += i.duracao();
            } else {
                ocupado += i.duracao();
                // transicoes de ou para ociosidade nao contam
                if (anterior != null && !anterior.ocioso()) {
                    boolean mudouPid = !i.pid().equals(anterior.pid());
                    if (mudouPid) trocasProcesso++;
                    if (mudouPid || !i.tid().equals(anterior.tid())) trocasThread++;
                }
            }
            anterior = i;
        }

        return new Metricas(
            medias(processos), medias(threads),
            duracao, ocupado, ocioso, 100.0 * ocupado / duracao,
            (double) processos.size() / duracao,
            (double) threads.size() / duracao,
            trocasProcesso, trocasThread);
    }

    private static Metricas.Medias medias(List<? extends Escalonavel> lista) {
        return new Metricas.Medias(
            lista.stream().mapToInt(CalculadoraMetricas::resposta).average().orElse(0),
            lista.stream().mapToInt(Escalonavel::getEspera).average().orElse(0),
            lista.stream().mapToInt(CalculadoraMetricas::retorno).average().orElse(0));
    }
}