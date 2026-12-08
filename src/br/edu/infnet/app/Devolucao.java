package br.edu.infnet.app;

public class Devolucao implements Rastreavel {
    private String codigoOriginal;
    private String motivo;
    private HistoricoRastreamento rastreamento;

    public Devolucao(String codigoOriginal, String motivo) {
        this.codigoOriginal = codigoOriginal;
        this.motivo = motivo;
        this.rastreamento = new HistoricoRastreamento("Devolução [" + codigoOriginal + "] iniciada - Motivo: " + motivo);
    }

    public void atualizarStatus(String novoStatus) {
        rastreamento.registrarEvento(novoStatus);
    }

    @Override
    public String statusAtual() {
        return rastreamento.getUltimoStatus();
    }
}