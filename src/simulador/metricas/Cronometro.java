package simulador.metricas;

import java.util.Arrays;

public class Cronometro {
    private static final int REPETICOES = 5; // minimo do enunciado
    private static final int LOTE = 1000;    // simulacoes por repeticao

    // Retorna a mediana, em ms, do tempo de UMA simulacao
    public static double medianaMs(Runnable simulacao) {
        // Aquecimento: reduz o efeito da compilacao JIT do Java
        for (int i = 0; i < LOTE; i++) simulacao.run();

        double[] tempos = new double[REPETICOES];
        for (int r = 0; r < REPETICOES; r++) {
            long inicio = System.nanoTime();
            for (int i = 0; i < LOTE; i++) simulacao.run();
            long total = System.nanoTime() - inicio;
            tempos[r] = total / 1_000_000.0 / LOTE;
        }

        Arrays.sort(tempos);
        return tempos[REPETICOES / 2];
    }
}