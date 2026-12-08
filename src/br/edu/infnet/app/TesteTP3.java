package br.edu.infnet.app;

import java.util.ArrayList;
import java.util.List;

public class TesteTP3 {
    public static void main(String[] args) {
        // Tentativa de instanciar a classe abstrata Pedido diretamente comentada
        //Pedido PedidoInvalido = new Pedido("ERR0001" ,5.0);
        //Erro de compilação esperado: "Cannot instantiate the type Pedido"(Pedido é abstrata);
        
        System.out.println("=== 1,2,3,4 e 7: Criação controlada e despacho Poliformico ===");
        List<Pedido> filaPedidos = new ArrayList<>();

        // Capturando erro de peso <=0 com IllegalArgumentException
        try {
            Pedido pPesoInvalido = new PedidoPadrao("ERR1001", -3.5);
            filaPedidos.add(pPesoInvalido);
        } catch (IllegalArgumentException    e) {
            System.out.println("[Bloqueio de peso] " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.out.println("[Bloqueio de Destino] " + e.getMessage());
        } finally {
            System.out.println("Tentativa de criação teste de peso concluida.");
        }

        // Capturando erro de Cidade não atendida DestinoInvalidoException
        try {
            Pedido pCidadeInvalida = new PedidoExpresso("ERR1002", 4.0, new Endereco("Rua Central, 10", "Manaus"), Prioridade.URGENTE, 30.0);
            filaPedidos.add(pCidadeInvalida);
            
        } catch (IllegalArgumentException e) {
            System.out.println("[Bloqueio de Peso] " + e.getMessage());
        } catch (DestinoInvalidoException e) {
            System.out.println("[Bloqueio de Destino] " + e.getMessage());
        } finally {
            System.out.println("Tentativa Criação teste Destino concluida.");
        }
        System.out.println();
        // Criando Pedido Válidos 2 padroes e 2 expressos para ex 1 a 6 e 8
        try {
            PedidoPadrao pad1 = new PedidoPadrao("PAD1001", 6.0, new Endereco("Av. Paulista, 100", "São Paulo"), Prioridade.PADRAO);
            PedidoPadrao pad2 = new PedidoPadrao("PAD1002", 10.0);
            PedidoExpresso exp1 = new PedidoExpresso("EXP2001", 3.0, new Endereco("Quadra 102, Lote 5", "Brasília"), Prioridade.URGENTE, 25.0);
            PedidoExpresso exp2 = new PedidoExpresso("EXP2002", 8.0, new Endereco("Rua XV, 400", "Curitiba"), Prioridade.URGENTE, 40.0);
            // Atualizado Histórico de Rastreamento
            pad1.atualizarStatus("Pedido Padrão [" + pad1.getCodigo() + "] em rota de entrega");
            exp1.atualizarStatus("Pedido Expresso [" + exp1.getCodigo() + "] saiu para entrega prioritária");
            
            filaPedidos.add(pad1);
            filaPedidos.add(pad2);
            filaPedidos.add(exp1);
            filaPedidos.add(exp2);


        } catch (IllegalArgumentException | DestinoInvalidoException e) {
            System.out.println("Erro inesperado ao criar pedido válidos: " +    e.getMessage());
            
        } finally {
            System.out.println("Tentátiva de criação lote válido concluída.");
        }

        // Processamento Polifórmico sem if ou instanceof
        double custoTotalGeral = 0.0;
        for(Pedido p : filaPedidos) {
            double custo = p.calcularCustoTotal();
            custoTotalGeral += custo;
            System.out.printf("%s | Custo Total: R$ %.2f%n", p.obterResumo(), custo);
        }
        System.out.printf("Custo Total Consolidado: R$ %.2f%n", custoTotalGeral);
        System.out.println("Nota Polimorfismo: A JVM identifica em tempo de execução a classe real de cada instância na memória e executa sua respectiva sobrescrita de calcularCustoTotal().");
        
        // Coleção Heterogenia de Rastreavel Pedido + Devolução
        System.out.println();
        System.out.println("=== EX. 5 e 6: Rastreamento Unificado (Interface + Composição) ===");
        Devolucao dev1 = new Devolucao("PAD0999", "Tamanho incorreto");
        dev1.atualizarStatus("Devolução [PAD0999] recebida no centro de triagem");
        
        List<Rastreavel> itensRastreaveis = new ArrayList<>();
        for (Pedido p : filaPedidos) {
            itensRastreaveis.add((Rastreavel) p);
        }
        itensRastreaveis.add(dev1);

        for (Rastreavel item : itensRastreaveis) {
            System.out.println("Status -> " + item.statusAtual());
        }

        // Exportação para arquivo com try-with-resources + simulação de falha na escrita
        System.out.println("\n=== EX. 8: Gravação em Arquivo com try-with-resources ===");
        ExportadorRelatorio.exportarResumos(filaPedidos, "resumo_pedidos_tp3.txt");
        ExportadorRelatorio.testarFalhaDuranteEscrita(filaPedidos, "resumo_falha_tp3.txt");

        // Simulação de demanda semanal Arrays 1D e 2D + verificação de consistência
        System.out.println("\n=== EX. 9: Painel Semanal de Demanda (Arrays 1D e 2D) ===");
        String[] diasSemana = {"Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo"};
        int[] totalEsperadoDia = {15, 22, 18, 25, 30, 12, 8}; // Array 1D (7 dias)

        // Array 2D: [dia][0 = Padrão, 1 = Expresso] (Quinta-feira propositalmente inconsistente: 15 + 8 = 23 != 25)
        int[][] pedidosPorTipo = {
            {10, 5},  // Segunda: 15 (OK)
            {14, 8},  // Terça: 22 (OK)
            {11, 7},  // Quarta: 18 (OK)
            {15, 8},  // Quinta: 23 != 25 (Inconsistência intencional para demonstrar validação)
            {18, 12}, // Sexta: 30 (OK)
            {9, 3},   // Sábado: 12 (OK)
            {6, 2}    // Domingo: 8 (OK)
        };

        for (int dia = 0; dia < diasSemana.length; dia++) {
            int qtdPadrao = pedidosPorTipo[dia][0];
            int qtdExpresso = pedidosPorTipo[dia][1];
            int somaTipos = qtdPadrao + qtdExpresso;
            int esperado = totalEsperadoDia[dia];

            String statusAuditoria = (somaTipos == esperado)
                    ? "OK"
                    : "ALERTA: Divergência detectada (soma=" + somaTipos + " vs esperado=" + esperado + ")";

            System.out.printf("%-8s | Padrão: %-2d | Expresso: %-2d | Total 1D: %-2d | Status: %s%n",
                    diasSemana[dia], qtdPadrao, qtdExpresso, esperado, statusAuditoria);
        } 

       }

}
