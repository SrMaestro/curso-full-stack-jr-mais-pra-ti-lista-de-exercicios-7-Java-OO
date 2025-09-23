package Exercicios06;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Dinheiro {
    private final BigDecimal valor;
    private final Moeda moeda;

    public Dinheiro(BigDecimal valor, Moeda moeda) {
        if (valor == null) {
            throw new IllegalArgumentException("Valor não pode ser nulo");
        }
        if (moeda == null) {
            throw new IllegalArgumentException("Moeda não pode ser nula");
        }
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo");
        }

        this.valor = valor.setScale(2, RoundingMode.HALF_EVEN); // Arredondamento bancário
        this.moeda = moeda;
    }

    public Dinheiro(double valor, Moeda moeda) {
        this(BigDecimal.valueOf(valor), moeda);
    }

    // Getters
    public BigDecimal getValor() {
        return valor;
    }

    public Moeda getMoeda() {
        return moeda;
    }

    // Operações matemáticas (retornam novas instâncias)
    public Dinheiro adicionar(Dinheiro outro) {
        validarMoedaCompativel(outro);
        return new Dinheiro(this.valor.add(outro.valor), this.moeda);
    }

    public Dinheiro subtrair(Dinheiro outro) {
        validarMoedaCompativel(outro);
        BigDecimal novoValor = this.valor.subtract(outro.valor);
        if (novoValor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Resultado não pode ser negativo");
        }
        return new Dinheiro(novoValor, this.moeda);
    }

    public Dinheiro multiplicar(int multiplicador) {
        if (multiplicador < 0) {
            throw new IllegalArgumentException("Multiplicador não pode ser negativo");
        }
        return new Dinheiro(this.valor.multiply(BigDecimal.valueOf(multiplicador)), this.moeda);
    }

    public Dinheiro aplicarDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 100) {
            throw new IllegalArgumentException("Porcentagem deve estar entre 0 e 100");
        }
        BigDecimal fatorDesconto = BigDecimal.ONE.subtract(
                BigDecimal.valueOf(porcentagem).divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_EVEN)
        );
        return new Dinheiro(this.valor.multiply(fatorDesconto), this.moeda);
    }

    private void validarMoedaCompativel(Dinheiro outro) {
        if (!this.moeda.equals(outro.moeda)) {
            throw new IllegalArgumentException("Moedas incompatíveis: " + this.moeda + " != " + outro.moeda);
        }
    }

    // equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dinheiro dinheiro = (Dinheiro) o;
        return Objects.equals(valor, dinheiro.valor) && moeda == dinheiro.moeda;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, moeda);
    }

    @Override
    public String toString() {
        return String.format("%s %.2f", moeda.getSimbolo(), valor);
    }
}