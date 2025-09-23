package Exercicios03;

import Exercicios03.Funcionario;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Desenvolvedor extends Funcionario {

    public Desenvolvedor(String nome, BigDecimal salario) {
        super(nome, salario);
    }

    @Override
    public BigDecimal calcularBonus() {
        // 10% do salário = salário * 0.10
        return salario.multiply(new BigDecimal("0.10"))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return String.format("Exercicios03.Desenvolvedor: %s - Salário: R$ %s - Bônus: R$ %s",
                nome,
                salario.setScale(2, RoundingMode.HALF_UP),
                calcularBonus());
    }
}