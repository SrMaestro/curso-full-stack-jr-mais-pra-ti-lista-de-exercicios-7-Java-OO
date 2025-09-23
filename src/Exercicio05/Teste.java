package Exercicio05;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PAGAMENTOS - DEMONSTRAÇÃO DE POLIMORFISMO ===\n");

        // Criando lista de formas de pagamento (polimorfismo)
        List<FormaPagamento> formasPagamento = new ArrayList<>();

        try {
            formasPagamento.add(new CartaoCredito("1234567812345678", "João Silva", "12/25", "123"));
            formasPagamento.add(new Boleto("00193373700000010000500940144816060680935031",
                    LocalDate.now().plusDays(5)));
            formasPagamento.add(new Pix("joao.silva@email.com", "email"));
            formasPagamento.add(new Pix("12345678901", "cpf"));
            formasPagamento.add(new Pix("+5511999999999", "telefone"));

        } catch (Exception e) {
            System.out.println("Erro ao criar formas de pagamento: " + e.getMessage());
        }

        // Demonstração 1: Pagamentos válidos
        System.out.println("=== PAGAMENTOS VÁLIDOS ===\n");

        BigDecimal[] valores = {
                new BigDecimal("150.50"),
                new BigDecimal("299.99"),
                new BigDecimal("750.00"),
                new BigDecimal("50.00"),
                new BigDecimal("1200.00")
        };

        for (int i = 0; i < formasPagamento.size() && i < valores.length; i++) {
            FormaPagamento forma = formasPagamento.get(i);
            BigDecimal valor = valores[i];

            System.out.println("Tentativa " + (i + 1) + ": " + forma.getDescricao());

            try {
                forma.realizarPagamento(valor);
            } catch (PagamentoInvalidoException e) {
                System.out.println("❌ Erro no pagamento: " + e.getMessage());
            }
            System.out.println("─".repeat(50));
        }

        // Demonstração 2: Pagamentos inválidos (tratamento de exceções)
        System.out.println("\n=== TESTES DE VALIDAÇÃO E EXCEÇÕES ===\n");

        // Teste 1: Cartão com número inválido
        System.out.println("1. Teste - Cartão com número inválido:");
        try {
            FormaPagamento cartaoInvalido = new CartaoCredito("1234", "Maria", "12/25", "123");
            cartaoInvalido.realizarPagamento(new BigDecimal("100.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Erro inesperado: " + e.getMessage());
        }

        // Teste 2: Exercicio05.Boleto vencido
        System.out.println("\n2. Teste - Exercicio05.Boleto vencido:");
        try {
            FormaPagamento boletoVencido = new Boleto("00193373700000010000500940144816060680935031",
                    LocalDate.now().minusDays(1));
            boletoVencido.realizarPagamento(new BigDecimal("200.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Teste 3: PIX com email inválido
        System.out.println("\n3. Teste - PIX com email inválido:");
        try {
            FormaPagamento pixInvalido = new Pix("email-invalido", "email");
            pixInvalido.realizarPagamento(new BigDecimal("50.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Teste 4: Valor negativo
        System.out.println("\n4. Teste - Valor de pagamento negativo:");
        try {
            FormaPagamento formaValida = new Pix("chavevalida123", "aleatoria");
            formaValida.realizarPagamento(new BigDecimal("-10.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Teste 5: Limite excedido
        System.out.println("\n5. Teste - Limite do cartão excedido:");
        try {
            FormaPagamento cartao = new CartaoCredito("1234567812345678", "João", "12/25", "123");
            cartao.realizarPagamento(new BigDecimal("6000.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("❌ Erro esperado: " + e.getMessage());
        }

        // Demonstração 3: Processamento em lote (polimorfismo)
        System.out.println("\n=== PROCESSAMENTO EM LOTE (POLIMORFISMO) ===\n");

        List<FormaPagamento> lotePagamentos = new ArrayList<>();
        lotePagamentos.add(new CartaoCredito("1111222233334444", "Carlos Santos", "08/26", "456"));
        lotePagamentos.add(new Boleto("00193373700000020000500940144816060680935032",
                LocalDate.now().plusDays(10)));
        lotePagamentos.add(new Pix("+5511888888888", "telefone"));

        BigDecimal valorLote = new BigDecimal("89.90");

        for (FormaPagamento forma : lotePagamentos) {
            System.out.println("Processando: " + forma.getDescricao());
            try {
                forma.realizarPagamento(valorLote);
                System.out.println("✅ Sucesso no processamento!");
            } catch (PagamentoInvalidoException e) {
                System.out.println("❌ Falha no processamento: " + e.getMessage());
            }
            System.out.println("─".repeat(50));
        }

        System.out.println("=== FIM DA DEMONSTRAÇÃO ===");
    }
}
