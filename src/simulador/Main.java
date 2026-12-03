package simulador;

import java.util.List;
import simulador.carga.Carga;
import simulador.carga.CargasExemplo;
import simulador.metricas.CalculadoraMetricas;
import simulador.modelo.Escalonavel;
import simulador.modelo.PCB;
import simulador.simulacao.Intervalo;
import simulador.simulacao.Resultado;

public class Main {
    public static void main(String[] args) {
        Carga carga = CargasExemplo.secao5();
        PCB p1 = carga.processos().get(0);
        PCB p2 = carga.processos().get(1);

        // Temporario: no futuro, o simulador fara este preenchimento
        preencher(p1, 0, 5, 0);
        preencher(p2, 5, 6, 4);
        preencher(p1.getThreads().get(0), 0, 3, 0);
        preencher(p1.getThreads().get(1), 3, 5, 3);
        preencher(p2.getThreads().get(0), 5, 6, 4);

        Resultado r = new Resultado(carga, List.of(
    new Intervalo(0, 3, 1, 1),
    new Intervalo(3, 5, 1, 2),
    new Intervalo(5, 6, 2, 1)),
    List.of());

        System.out.println(CalculadoraMetricas.calcular(r));

        double ms = simulador.metricas.Cronometro.medianaMs(carga.processos().get(0)::reiniciar); //TODO temporario, relogio precisa dos algoritmos e simulador
simulador.metricas.Relatorio.imprimirTempo(ms);
    }

    private static void preencher(Escalonavel e, int primeira, int fim, int espera) {
        e.registrarExecucao(primeira);
        e.concluir(fim);
        e.acumularEspera(espera);
    }
}