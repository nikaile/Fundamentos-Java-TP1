package br.edu.infnet.app;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.List;

public abstract class Pedido {
    private static int totalPedidosCriados = 0;
    private static final List<String> CIDADES_ATENDIDAS = List.of(
        "São Paulo", "Brasília", "Curitiba", "Rio de Janeiro", "Valparaíso de Goiás"    
    );
    private String codigo;
    private double peso;
    private Endereco destino;
    private Prioridade prioridade;
    private LocalDateTime criadoEm; 



public Pedido(String codigo, double peso, Endereco destino, Prioridade prioridade) throws DestinoInvalidoException {
    if(peso <=0 ){
        throw new IllegalArgumentException("Peso inválido (" + peso + "kg).O Peso deve ser maior que zero.");
    }

    Endereco enderecoFinal = (destino != null) ? destino : new Endereco("Centro de Distribuição", "Brasília");
    if(!CIDADES_ATENDIDAS.contains(enderecoFinal.getCidade())) {
        throw new DestinoInvalidoException("A cidade " + enderecoFinal.getCidade() + "não está na rota de atendimento.");
    }

    this.codigo = codigo;
    this.peso = peso;
    this.destino = enderecoFinal;
    this.prioridade = (prioridade != null) ? prioridade : Prioridade.PADRAO;
    this.criadoEm = LocalDateTime.now();
    totalPedidosCriados ++;
}

// Delega para o principal com destino e prioridade padrão
public Pedido(String codigo, double peso) throws DestinoInvalidoException {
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
// Contrato obrigatório para calcular todas as subclasses
public abstract double calcularCustoTotal();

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