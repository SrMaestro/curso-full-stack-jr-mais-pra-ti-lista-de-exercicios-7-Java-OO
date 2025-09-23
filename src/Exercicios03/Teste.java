package Exercicios03;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Teste {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CÁLCULO DE BÔNUS ===\n");

        // Criando uma lista de funcionários
        List<Funcionario> funcionarios = new ArrayList<>();

        // Adicionando diferentes tipos de funcionários
        try {
            funcionarios.add(new Gerente("Carlos Silva", new BigDecimal("15000.00")));
            funcionarios.add(new Desenvolvedor("Ana Souza", new BigDecimal("8000.00")));
            funcionarios.add(new Gerente("Mariana Oliveira", new BigDecimal("12000.50")));
            funcionarios.add(new Desenvolvedor("Pedro Santos", new BigDecimal("5500.75")));
            funcionarios.add(new Desenvolvedor("Juliana Costa", new BigDecimal("9500.00")));

        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar funcionário: " + e.getMessage());
            return;
        }

        // Exibindo os bônus de cada funcionário
        System.out.println("=== BÔNUS DOS FUNCIONÁRIOS ===\n");

        for (Funcionario func : funcionarios) {
            BigDecimal bonus = func.calcularBonus();
            System.out.printf("%s - %s | Bônus: R$ %s%n",
                    func.getClass().getSimpleName(),
                    func.getNome(),
                    bonus);
        }

        // Exibição mais detalhada
        System.out.println("\n=== DETALHES COMPLETOS ===\n");

        for (Funcionario func : funcionarios) {
            System.out.println(func.toString());
        }

        // Estatísticas
        System.out.println("\n=== ESTATÍSTICAS ===\n");

        BigDecimal totalBonus = BigDecimal.ZERO;
        BigDecimal totalSalarios = BigDecimal.ZERO;

        for (Funcionario func : funcionarios) {
            totalBonus = totalBonus.add(func.calcularBonus());
            totalSalarios = totalSalarios.add(func.getSalario());
        }

        System.out.printf("Total de funcionários: %d%n", funcionarios.size());
        System.out.printf("Total em salários: R$ %.2f%n", totalSalarios);
        System.out.printf("Total em bônus: R$ %.2f%n", totalBonus);

        // Teste de validação (deve lançar exceção)
        System.out.println("\n=== TESTE DE VALIDAÇÃO ===\n");

        try {
            Funcionario invalido = new Desenvolvedor("", new BigDecimal("-1000.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }

        try {
            Funcionario salarioZero = new Gerente("João", BigDecimal.ZERO);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erro capturado: " + e.getMessage());
        }

    }
}
