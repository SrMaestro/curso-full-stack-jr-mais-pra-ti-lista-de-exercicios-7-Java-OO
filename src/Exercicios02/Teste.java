package Exercicios02;

import Exercicio01.Produto;

public class Teste {
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO DO MÉTODO aplicarDesconto ===\n");

        // Criando um produto de exemplo
        Produto notebook = new Produto("Notebook Dell", 2500.00, 10);
        System.out.println("Exercicio01.Produto criado:");
        System.out.println(notebook);

        // Teste 1: Aplicando desconto válido
        System.out.println("\n--- Teste 1: Desconto válido de 20% ---");
        try {
            System.out.println("Preço antes do desconto: R$ " + notebook.getPreco());
            notebook.aplicarDesconto(20.0);
            System.out.println("Preço após 20% de desconto: R$ " + notebook.getPreco());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste 2: Aplicando desconto de 0% (caso limite)
        System.out.println("\n--- Teste 2: Desconto válido de 0% ---");
        try {
            Produto mouse = new Produto("Mouse Logitech", 150.00, 25);
            System.out.println("Preço antes do desconto: R$ " + mouse.getPreco());
            mouse.aplicarDesconto(0.0);
            System.out.println("Preço após 0% de desconto: R$ " + mouse.getPreco());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste 3: Aplicando desconto de 50% (caso limite)
        System.out.println("\n--- Teste 3: Desconto válido de 50% ---");
        try {
            Produto teclado = new Produto("Teclado Mecânico", 300.00, 15);
            System.out.println("Preço antes do desconto: R$ " + teclado.getPreco());
            teclado.aplicarDesconto(50.0);
            System.out.println("Preço após 50% de desconto: R$ " + teclado.getPreco());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste 4: Tentando aplicar desconto negativo (deve lançar exceção)
        System.out.println("\n--- Teste 4: Desconto inválido (-10%) ---");
        try {
            Produto monitor = new Produto("Monitor 24\"", 800.00, 8);
            System.out.println("Preço antes da tentativa de desconto: R$ " + monitor.getPreco());
            monitor.aplicarDesconto(-10.0);
            System.out.println("Preço após desconto: R$ " + monitor.getPreco());
        } catch (Exception e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }

        // Teste 5: Tentando aplicar desconto acima de 50% (deve lançar exceção)
        System.out.println("\n--- Teste 5: Desconto inválido (60%) ---");
        try {
            Produto impressora = new Produto("Impressora Laser", 1200.00, 5);
            System.out.println("Preço antes da tentativa de desconto: R$ " + impressora.getPreco());
            impressora.aplicarDesconto(60.0);
            System.out.println("Preço após desconto: R$ " + impressora.getPreco());
        } catch (Exception e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }

        // Teste 6: Verificando que o produto original não foi afetado pelas exceções
        System.out.println("\n--- Teste 6: Verificação de estado do produto ---");
        System.out.println("Estado final do notebook (após desconto válido de 20%):");
        System.out.println(notebook);

        System.out.println("\n=== Fim da demonstração ===");
    }
}
