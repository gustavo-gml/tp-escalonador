package simulador;

import simulador.modelo.PCB;

public class Main {
    public static void main(String[] args) {
        PCB p1 = new PCB(1, 0, 1);
        p1.adicionarThread(1, 0, 1, 3);
        p1.adicionarThread(2, 0, 1, 2);

        System.out.println("Demanda: " + p1.getDemanda());
        p1.getThreads().get(0).executar(1);
        System.out.println("Restante: " + p1.getRestante());
        p1.reiniciar();
        System.out.println("Apos reiniciar: " + p1.getRestante());
    }
}