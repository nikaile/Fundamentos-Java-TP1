package br.edu.infnet.app;

import java.util.ArrayList;
import java.util.List;

public class HistoricoRastreamento {
    private List<String> eventos = new ArrayList<>();

    public HistoricoRastreamento(String statusInicial) {
        registrarEvento(statusInicial);
    }

    public void registrarEvento(String evento) {
        if(evento != null && !evento.isBlank()) {
            eventos.add(evento);
        }
    }
    public String getUltimoStatus() {
        return eventos.get(eventos.size() - 1);
    }

    public List<String> getEventos() {
        return List.copyOf(eventos);
    }
}
