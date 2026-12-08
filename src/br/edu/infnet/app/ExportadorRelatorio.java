package br.edu.infnet.app;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportadorRelatorio {

    // Grava resumo usando try-with-resources (fechamento automático garantido)
    public static void exportarResumos(List<Pedido> pedidos, String caminhoArquivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            writer.write("=== Resumo Diário de Pedidos Processados ===");
            writer.newLine();
            for (Pedido p : pedidos) {
                writer.write(p.obterResumo() + String.format(" | Custo: R$ %.2f", p.calcularCustoTotal()));
                writer.newLine();
            }
            System.out.println("Arquivo gravado com sucesso em: " + caminhoArquivo);
        } catch (IOException e) {
            System.err.println("Erro de I/O ao gravar Relatório: " + e.getMessage());
        }
    }

    // Abre arquivo e provoca falha intencional durante a escrita
    public static void testarFalhaDuranteEscrita(List<Pedido> pedidos, String caminhoArquivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            writer.write("Cabeçalho gravado após abertura bem-sucedida do arquivo...");
            writer.newLine();

            if (pedidos != null) {
                // Simula falha de disco/fluxo no meio da escrita após o recurso já estar aberto
                throw new IOException("Falha simulada de transmissão durante a gravação de lote.");
            }
        } catch (IOException e) {
            System.out.println("Exceção capturada durante escrita: " + e.getMessage());
            System.out.println("Garantia do try-with-resources: o BufferedWriter implementa AutoCloseable, "
                    + "então a JVM invocou writer.close() automaticamente antes de entrar no catch.");
        }
    }
}