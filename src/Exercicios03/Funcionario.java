package Exercicios03;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Funcionario {
    protected String nome;
    protected BigDecimal salario;

    // Construtor
    public Funcionario(String nome, BigDecimal salario) {
        setNome(nome);
        setSalario(salario);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    // Setters com validações
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
        this.nome = nome.trim();
    }

    public void setSalario(BigDecimal salario) {
        if (salario == null) {
            throw new IllegalArgumentException("Salário não pode ser nulo");
        }
        if (salario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Salário deve ser positivo");
        }
        this.salario = salario;
    }

    // Método abstrato para calcular bônus
    public abstract BigDecimal calcularBonus();

    @Override
    public String toString() {
        return String.format("%s - Salário: R$ %s", nome, salario.setScale(2, RoundingMode.HALF_UP));
    }
}