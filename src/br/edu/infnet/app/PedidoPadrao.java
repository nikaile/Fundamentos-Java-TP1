package br.edu.infnet.app;

public class PedidoPadrao extends Pedido implements Rastreavel {
    private HistoricoRastreamento rastreamento;

    public PedidoPadrao(String codigo, double peso, Endereco destino, Prioridade prioridade) throws DestinoInvalidoException {
        super(codigo, peso, destino, prioridade);
        this.rastreamento = new HistoricoRastreamento("Pedido [" + codigo + "] registrado na triagem");
    }

    public PedidoPadrao(String codigo, double peso) throws DestinoInvalidoException{
        super(codigo, peso);
        this.rastreamento = new HistoricoRastreamento("Pedido [" + codigo + "] registrado na triagem");
    }

    public void atualizarStatus(String novoStatus) {
        rastreamento.registrarEvento(novoStatus);
    }
    
    @Override
    public String statusAtual() {
        return rastreamento.getUltimoStatus();
    }

    @Override
    public double calcularCustoTotal(){
        return getPeso() * 5.0;
    }


}
