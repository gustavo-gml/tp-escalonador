package simulador;

import java.io.IOException;
import java.nio.file.Path;
import simulador.carga.Carga;
import simulador.carga.LeitorCSV;
import simulador.modelo.PCB;

public class Main {
    public static void main(String[] args) throws IOException {
        Carga carga = LeitorCSV.ler(Path.of("dados/secao5.csv"));
        for (PCB p : carga.processos()) {
            System.out.println("P" + p.getPid() + ": " + p.getThreads().size()
                + " thread(s), demanda " + p.getDemanda());
        }
    }
}