package Exercicios03;

import Exercicios03.Funcionario;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Gerente extends Funcionario {

    public Gerente(String nome, BigDecimal salario) {
        super(nome, salario);
    }

    @Override
    public BigDecimal calcularBonus() {
        // 20% do salário = salário * 0.20
        return salario.multiply(new BigDecimal("0.20"))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return String.format("Exercicios03.Gerente: %s - Salário: R$ %s - Bônus: R$ %s",
                nome,
                salario.setScale(2, RoundingMode.HALF_UP),
                calcularBonus());
    }
}