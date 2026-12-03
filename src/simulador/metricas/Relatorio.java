package simulador.metricas;

import simulador.modelo.Escalonavel;
import simulador.modelo.PCB;
import simulador.modelo.TCB;
import simulador.simulacao.EventoQuantum;
import simulador.simulacao.Intervalo;
import simulador.simulacao.Resultado;

public class Relatorio {
    public static void imprimir(Resultado r, String configuracao) {
        System.out.println("Carga: " + r.carga().nome());
        System.out.println("Configuracao: " + configuracao);

        System.out.println("\nLinha do tempo");
        for (Intervalo i : r.intervalos()) {
            String quem = i.ocioso() ? "CPU ociosa" : "P" + i.pid() + "/T" + i.tid();
            System.out.printf("[%d, %d) %s%n", i.inicio(), i.fim(), quem);
        }

        if (!r.eventos().isEmpty()) {
            System.out.println("\nFins de quantum");
            for (EventoQuantum e : r.eventos()) {
                System.out.printf("t=%d %s P%d/T%d%n",
                    e.instante(), e.nivel(), e.pid(), e.tid());
            }
        }

        System.out.printf("%n%-8s %7s %7s %8s %9s %8s %6s %7s%n", "Entidade",
            "Chegada", "Demanda", "Primeira", "Conclusao", "Resposta", "Espera", "Retorno");
        for (PCB p : r.carga().processos()) {
            linha("P" + p.getPid(), p);
        }
        for (PCB p : r.carga().processos()) {
            for (TCB t : p.getThreads()) {
                linha("P" + t.getPid() + "/T" + t.getTid(), t);
            }
        }

        Metricas m = CalculadoraMetricas.calcular(r);
        System.out.println();
        medias("Processos", m.processos());
        medias("Threads", m.threads());
        System.out.printf("Duracao: %d | Ocupado: %d | Ocioso: %d | Utilizacao: %.2f%%%n",
            m.duracao(), m.ocupado(), m.ocioso(), m.utilizacao());
        System.out.printf("Vazao: %.3f processos/u.t. | %.3f threads/u.t.%n",
            m.vazaoProcessos(), m.vazaoThreads());
        System.out.printf("Trocas: %d de processo | %d de thread%n",
            m.trocasProcesso(), m.trocasThread());
    }

    private static void linha(String nome, Escalonavel e) {
        System.out.printf("%-8s %7d %7d %8d %9d %8d %6d %7d%n", nome,
            e.getChegada(), e.getDemanda(), e.getPrimeiraExecucao(), e.getConclusao(),
            CalculadoraMetricas.resposta(e), e.getEspera(),
            CalculadoraMetricas.retorno(e));
    }

    private static void medias(String nivel, Metricas.Medias m) {
        System.out.printf("Medias %s: resposta %.2f | espera %.2f | retorno %.2f%n",
            nivel, m.resposta(), m.espera(), m.retorno());
    }

    public static void imprimirTempo(double medianaMs) {
    System.out.printf("Tempo real (mediana): %.6f ms%n", medianaMs);
}
}