package simulador.carga;

import java.util.List;

import simulador.modelo.PCB;

public record Carga(String nome, List<PCB> processos) {
    public Carga {
        processos = List.copyOf(processos); // preserva a ordem de entrada
    }
}
