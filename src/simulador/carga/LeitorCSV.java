package simulador.carga;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import simulador.modelo.PCB;

public class LeitorCSV {
    private static final String CABECALHO =
        "pid,chegada_processo,prioridade_processo,tid,chegada_thread,prioridade_thread,demanda";

    public static Carga ler(Path arquivo) throws IOException {
        List<String> linhas = Files.readAllLines(arquivo);
        // replace remove o BOM que alguns editores colocam no inicio
        if (linhas.isEmpty() || !linhas.get(0).replace("\uFEFF", "").trim().equals(CABECALHO)) {
            throw new IllegalArgumentException("Cabecalho esperado: " + CABECALHO);
        }

        Map<Integer, PCB> processos = new LinkedHashMap<>();

        for (int i = 1; i < linhas.size(); i++) {
            String linha = linhas.get(i).trim();
            if (linha.isEmpty()) continue;

            int[] v = converter(linha, i + 1);
            PCB p = processos.computeIfAbsent(v[0], pid -> new PCB(pid, v[1], v[2]));

            if (p.getChegada() != v[1] || p.getPrioridade() != v[2]) {
                throw new IllegalArgumentException(
                    "Linha " + (i + 1) + ": dados do processo divergem de linha anterior");
            }
            p.adicionarThread(v[3], v[4], v[5], v[6]);
        }

        Carga carga = new Carga(arquivo.getFileName().toString(),
                                new ArrayList<>(processos.values()));
        ValidadorCarga.validar(carga);
        return carga;
    }

    private static int[] converter(String linha, int numero) {
        String[] campos = linha.split(",", -1);
        if (campos.length != 7) {
            throw new IllegalArgumentException("Linha " + numero + ": esperados 7 campos");
        }
        int[] valores = new int[7];
        try {
            for (int i = 0; i < 7; i++) valores[i] = Integer.parseInt(campos[i].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Linha " + numero + ": valor nao inteiro");
        }
        return valores;
    }
}