package simulador.carga;

import java.util.List;
import simulador.modelo.PCB;

public class CargasExemplo {
    public static Carga secao5() {
        PCB p1 = new PCB(1, 0, 1);
        p1.adicionarThread(1, 0, 1, 3);
        p1.adicionarThread(2, 0, 1, 2);
        PCB p2 = new PCB(2, 1, 1);
        p2.adicionarThread(1, 1, 1, 1);
        return new Carga("secao5", List.of(p1, p2));
    }
}