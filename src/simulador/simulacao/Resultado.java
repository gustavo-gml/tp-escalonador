package simulador.simulacao;

import java.util.List;
import simulador.carga.Carga;

public record Resultado(Carga carga, List<Intervalo> intervalos,
                        List<EventoQuantum> eventos) {
    public Resultado {
        intervalos = List.copyOf(intervalos);
        eventos = List.copyOf(eventos);
    }
}