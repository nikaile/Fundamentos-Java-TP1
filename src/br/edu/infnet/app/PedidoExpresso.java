package br.edu.infnet.app;

public class PedidoExpresso extends Pedido implements Rastreavel {
    private double taxaUrgencia;
    private HistoricoRastreamento rastreamento;

    public PedidoExpresso(String codigo, double peso, Endereco destino, Prioridade prioridade, double taxaUrgencia) throws DestinoInvalidoException {
        super(codigo, peso, destino, prioridade);
        this.taxaUrgencia = (taxaUrgencia >= 0) ? taxaUrgencia : 0.0;
        this.rastreamento = new HistoricoRastreamento("Pedido Expresso [" + codigo + "] em despacho prioritário");
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    public void atualizarStatus(String novoStatus) {
        rastreamento.registrarEvento(novoStatus);
    }

    @Override
    public String statusAtual() {
        return rastreamento.getUltimoStatus();
    }

    @Override
    public double calcularCustoTotal() {
        return (getPeso() * 5.0) + taxaUrgencia;
    }

}
