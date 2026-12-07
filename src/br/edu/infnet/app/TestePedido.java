package br.edu.infnet.app;

public class TestePedido {
    public static void main(String[] args) {
        Pedido p1 = new Pedido("ABC1234", 12.5, new Endereco("Av. Paulista 11", "São Paulo"), Prioridade.URGENTE);
        Pedido p2 = new Pedido("XYZ9879", 4.2, new Endereco("Rua das Flores, 45", "Curitiba"), Prioridade.LEVE);
        Pedido p3 = new Pedido("DEF5678", 8.0, new Endereco("Av. Atlântica, 500", "Rio de Janeiro"), Prioridade.PADRAO);
        // UTILIZANDO CONSTRUTOR REDUZIDO
        Pedido p4 = new Pedido("GHI1122", 15.3);
        Pedido p5 = new Pedido("JKL3344", 2.8);

        System.out.println("=== Listagem Completa dos Pedidos  ===");
        System.out.println(p1.obterResumo());
        System.out.println(p2.obterResumo());
        System.out.println(p3.obterResumo());
        System.out.println(p4.obterResumo());
        System.out.println(p5.obterResumo()); 
        
        //Tentando definir peso negativo e confirmando que o valor original foi preservado
        System.out.println("\n=== Teste de Encapsulamento do Peso  ===");
        boolean alterou = p1.setPeso(-10.0);
        System.out.println("Tentativa de alterar peso para -10.0 aceita? " + alterou);
        System.out.println("Peso atual preservado de " + p1.getCodigo() + ": " + p1.getPeso() + " kg");

        //Criando record DespachoPedido imutável a partir de um Pedido existente
        System.out.println("\n=== Registro de Despacho ===");
        DespachoPedido despacho = new DespachoPedido(p1.getCodigo(), p1.getPrioridade());
        System.out.println("Despacho gerado: " + despacho);

        //Consultando o total global de pedidos criados direto pela classe (static)
        System.out.println("\n=== Painel Totalizador Estático  ===");
        System.out.println("Total de pedidos criados no sistema: " + Pedido.getTotalPedidosCriados());
    
    }


}
