package br.edu.infnet.app;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

public class Pedido {
    private static int totalPedidosCriados = 0;
    private String codigo;
    private double peso;
    private Endereco destino;
    private Prioridade prioridade;
    private LocalDateTime criadoEm;



public Pedido(String codigo, double peso, Endereco destino, Prioridade prioridade) {
    this.codigo = codigo;
    this.peso = (peso > 0 ) ? peso: 0.1; // Peso fica positivo na criação
    this.destino = (destino != null) ? destino : new Endereco("Endereço não informado", "Indefinida");
    this.prioridade = (prioridade != null) ? prioridade : Prioridade.PADRAO;
    this.criadoEm = LocalDateTime.now();
    totalPedidosCriados ++;
}

// Delega para o principal com destino e prioridade padrão
public Pedido(String codigo, double peso) {
    this(codigo, peso, new Endereco("Centro de Distribuição", "Brasília"), Prioridade.PADRAO);
}

public static int getTotalPedidosCriados() {
    return totalPedidosCriados;
}

public String getCodigo() {
    return codigo;
}

public double getPeso(){
    return peso;
}

public boolean setPeso(double novoPeso) {
    if(novoPeso <= 0) {
        return false; // Rejeita 0 ou  negativos e mantém peso original
    }
    this.peso = novoPeso;
    return true;
}

public Endereco getDestino() {
    return destino;
}

public Prioridade getPrioridade() {
    return prioridade;
}

public LocalDateTime getCriadoEm() {
    return criadoEm;
}

public String obterResumo() {
    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    return String.format("Pedido [%s] | Peso: %.2f kg | Destino: %s | Prioridade: %s | Criado em: %s",
     codigo, peso, destino, prioridade, criadoEm.format(fmt));
    }

    @Override
    public String toString() {
        return obterResumo();
    }

}    