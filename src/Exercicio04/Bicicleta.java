package Exercicio04;

import Exercicio04.IMeioTransporte;

public class Bicicleta implements IMeioTransporte {
    private static final int VELOCIDADE_MAXIMA = 40;
    private static final int VELOCIDADE_MINIMA = 0;
    private int velocidadeAtual;
    private String tipo;

    public Bicicleta(String tipo) {
        this.tipo = tipo;
        this.velocidadeAtual = 0;
    }

    @Override
    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new OperacaoTransporteException("Incremento de velocidade deve ser positivo");
        }

        int novaVelocidade = velocidadeAtual + incremento;

        if (novaVelocidade > VELOCIDADE_MAXIMA) {
            throw new OperacaoTransporteException(
                    String.format("Exercicio04.Bicicleta não pode acelerar além de %d km/h. Tentativa: %d km/h",
                            VELOCIDADE_MAXIMA, novaVelocidade)
            );
        }

        velocidadeAtual = novaVelocidade;
        System.out.printf("Exercicio04.Bicicleta '%s' acelerou para %d km/h (+%d km/h)%n",
                tipo, velocidadeAtual, incremento);
    }

    @Override
    public void frear(int decremento) {
        if (decremento <= 0) {
            throw new OperacaoTransporteException("Decremento de velocidade deve ser positivo");
        }

        int novaVelocidade = velocidadeAtual - decremento;

        if (novaVelocidade < VELOCIDADE_MINIMA) {
            throw new OperacaoTransporteException(
                    String.format("Exercicio04.Bicicleta não pode frear abaixo de %d km/h. Tentativa: %d km/h",
                            VELOCIDADE_MINIMA, novaVelocidade)
            );
        }

        velocidadeAtual = novaVelocidade;
        System.out.printf("Exercicio04.Bicicleta '%s' freou para %d km/h (-%d km/h)%n",
                tipo, velocidadeAtual, decremento);
    }

    @Override
    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    @Override
    public String getTipo() {
        return "Exercicio04.Bicicleta: " + tipo;
    }

    @Override
    public String toString() {
        return String.format("Exercicio04.Bicicleta '%s' - Velocidade: %d km/h", tipo, velocidadeAtual);
    }
}