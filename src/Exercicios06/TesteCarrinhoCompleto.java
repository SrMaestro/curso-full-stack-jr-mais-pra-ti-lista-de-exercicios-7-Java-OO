package Exercicios06;

import java.math.BigDecimal;

public class TesteCarrinhoCompleto {
    public static void main(String[] args) {
        System.out.println("=== TESTE DO SISTEMA DE CARRINHO IMUTÁVEL ===\n");

        // Criando produtos
        Produto notebook = new Produto("P001", "Notebook Dell", new Dinheiro(2500.00, Moeda.BRL));
        Produto mouse = new Produto("P002", "Mouse Logitech", new Dinheiro(89.90, Moeda.BRL));
        Produto teclado = new Produto("P003", "Teclado Mecânico", new Dinheiro(299.99, Moeda.BRL));
        Produto monitor = new Produto("P004", "Monitor 24\"", new Dinheiro(799.00, Moeda.BRL));

        System.out.println("📦 Produtos criados:");
        System.out.println("- " + notebook);
        System.out.println("- " + mouse);
        System.out.println("- " + teclado);
        System.out.println("- " + monitor);

        // Teste 1: Carrinho vazio
        System.out.println("\n=== TESTE 1: CARRINHO VAZIO ===");
        Carrinho carrinhoVazio = Carrinho.criar();
        System.out.println(carrinhoVazio);

        // Teste 2: Adicionando itens
        System.out.println("\n=== TESTE 2: ADICIONANDO ITENS ===");
        Carrinho carrinho1 = carrinhoVazio
                .adicionarItem(new ItemCarrinho(notebook, 1))
                .adicionarItem(new ItemCarrinho(mouse, 2))
                .adicionarItem(new ItemCarrinho(teclado, 1));

        System.out.println("Carrinho após adicionar 3 itens:");
        System.out.println(carrinho1);

        // Teste 3: Adicionando item duplicado (deve somar quantidades)
        System.out.println("\n=== TESTE 3: ADICIONANDO ITEM DUPLICADO ===");
        Carrinho carrinho2 = carrinho1.adicionarItem(new ItemCarrinho(mouse, 1));
        System.out.println("Carrinho após adicionar mais 1 mouse:");
        System.out.println(carrinho2);

        // Teste 4: Removendo item
        System.out.println("\n=== TESTE 4: REMOVENDO ITEM ===");
        Carrinho carrinho3 = carrinho2.removerItem(teclado);
        System.out.println("Carrinho após remover teclado:");
        System.out.println(carrinho3);

        // Teste 5: Atualizando quantidade
        System.out.println("\n=== TESTE 5: ATUALIZANDO QUANTIDADE ===");
        Carrinho carrinho4 = carrinho3.atualizarQuantidade(notebook, 2);
        System.out.println("Carrinho após atualizar notebook para 2 unidades:");
        System.out.println(carrinho4);

        // Teste 6: Aplicando cupom de desconto
        System.out.println("\n=== TESTE 6: APLICANDO CUPOM DE 15% ===");
        Carrinho carrinhoComDesconto = carrinho4.aplicarCupom(15.0);
        System.out.println("Carrinho com 15% de desconto:");
        System.out.println(carrinhoComDesconto);

        // Teste 7: Aplicando desconto máximo (30%)
        System.out.println("\n=== TESTE 7: APLICANDO DESCONTO MÁXIMO (30%) ===");
        Carrinho carrinhoDescontoMaximo = carrinho4.aplicarCupom(30.0);
        System.out.println("Carrinho com 30% de desconto:");
        System.out.println(carrinhoDescontoMaximo);

        // Teste 8: Removendo cupom
        System.out.println("\n=== TESTE 8: REMOVENDO CUPOM ===");
        Carrinho carrinhoSemDesconto = carrinhoDescontoMaximo.removerCupom();
        System.out.println("Carrinho após remover cupom:");
        System.out.println(carrinhoSemDesconto);

        // Teste 9: Imutabilidade - verificando que carrinhos anteriores não mudaram
        System.out.println("\n=== TESTE 9: VERIFICANDO IMUTABILIDADE ===");
        System.out.println("Carrinho original (após teste 2):");
        System.out.println(carrinho1);
        System.out.println("\nCarrinho atual (sem desconto):");
        System.out.println(carrinhoSemDesconto);

        // Teste 10: Validações e exceções
        System.out.println("\n=== TESTE 10: VALIDAÇÕES E EXCEÇÕES ===");

        try {
            new ItemCarrinho(notebook, 0); // Quantidade zero
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Exceção capturada (quantidade zero): " + e.getMessage());
        }

        try {
            new ItemCarrinho(notebook, -1); // Quantidade negativa
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Exceção capturada (quantidade negativa): " + e.getMessage());
        }

        try {
            new Dinheiro(-100.00, Moeda.BRL); // Valor negativo
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Exceção capturada (valor negativo): " + e.getMessage());
        }

        try {
            carrinho4.aplicarCupom(-5.0); // Desconto negativo
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Exceção capturada (desconto negativo): " + e.getMessage());
        }

        try {
            carrinho4.aplicarCupom(35.0); // Desconto acima de 30%
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Exceção capturada (desconto acima de 30%): " + e.getMessage());
        }

        // Teste 11: Operações com Dinheiro
        System.out.println("\n=== TESTE 11: OPERAÇÕES COM DINHEIRO ===");
        Dinheiro valor1 = new Dinheiro(100.50, Moeda.BRL);
        Dinheiro valor2 = new Dinheiro(49.99, Moeda.BRL);

        System.out.println("Valor 1: " + valor1);
        System.out.println("Valor 2: " + valor2);
        System.out.println("Soma: " + valor1.adicionar(valor2));
        System.out.println("Subtração: " + valor1.adicionar(valor2).subtrair(valor1));
        System.out.println("Multiplicação (x3): " + valor1.multiplicar(3));
        System.out.println("Desconto de 10%: " + valor1.aplicarDesconto(10.0));

        // Teste 12: Fluxo completo de compra
        System.out.println("\n=== TESTE 12: FLUXO COMPLETO DE COMPRA ===");

        Carrinho fluxoFinal = Carrinho.criar()
                .adicionarItem(new ItemCarrinho(notebook, 1))
                .adicionarItem(new ItemCarrinho(mouse, 1))
                .adicionarItem(new ItemCarrinho(monitor, 1))
                .aplicarCupom(20.0);

        System.out.println("🎯 FLUXO FINAL DE COMPRA:");
        System.out.println(fluxoFinal);

        System.out.println("\n=== FIM DOS TESTES ===");
    }
}