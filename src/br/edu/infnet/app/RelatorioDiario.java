package br.edu.infnet.app;

public class RelatorioDiario {
    public static void main(String[] args) {
        int pedidosDiaFraco = 8;
        double pesoDiaFraco = 11.458;
        int pedidosDiaMovimentado = 1250;
        double pesodiaMovimentado = 16.8;
        System.out.println("===============================");
        System.out.println("=== Resumo Pedido dia Fraco ===");
        imprimirResumo(pedidosDiaFraco, pesoDiaFraco);
        System.err.println();

        System.out.println("===Resumo Pedido dia Movimentado ===");
        imprimirResumo(pedidosDiaMovimentado, pesodiaMovimentado);
        System.out.println("====================================");
    }
public static void imprimirResumo(int totalPedidos, double pesoMedio) {
    System.out.printf("Total Pedido: %-5d | Peso Medio: %.2f kg%n", totalPedidos, pesoMedio);
}

}   
