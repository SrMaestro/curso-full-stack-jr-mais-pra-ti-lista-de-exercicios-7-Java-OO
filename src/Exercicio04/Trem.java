package Exercicio04;

import Exercicio04.IMeioTransporte;

public class Trem implements IMeioTransporte {
    private static final int VELOCIDADE_MAXIMA = 120;
    private static final int VELOCIDADE_MINIMA = 0;
    private int velocidadeAtual;
    private String linha;

    public Trem(String linha) {
        this.linha = linha;
        this.velocidadeAtual = 0;
    }

    @Override
    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new OperacaoTransporteException("Incremento de velocidade deve ser positivo");
        }

        // Exercicio04.Trem acelera mais lentamente
        if (incremento > 20) {
            throw new OperacaoTransporteException("Exercicio04.Trem não pode acelerar mais que 20 km/h por vez");
        }

        int novaVelocidade = velocidadeAtual + incremento;

        if (novaVelocidade > VELOCIDADE_MAXIMA) {
            throw new OperacaoTransporteException(
                    String.format("Exercicio04.Trem não pode acelerar além de %d km/h. Tentativa: %d km/h",
                            VELOCIDADE_MAXIMA, novaVelocidade)
            );
        }

        velocidadeAtual = novaVelocidade;
        System.out.printf("Exercicio04.Trem da linha '%s' acelerou para %d km/h (+%d km/h)%n",
                linha, velocidadeAtual, incremento);
    }

    @Override
    public void frear(int decremento) {
        if (decremento <= 0) {
            throw new OperacaoTransporteException("Decremento de velocidade deve ser positivo");
        }

        // Exercicio04.Trem freia mais lentamente
        if (decremento > 30) {
            throw new OperacaoTransporteException("Exercicio04.Trem não pode frear mais que 30 km/h por vez");
        }

        int novaVelocidade = velocidadeAtual - decremento;

        if (novaVelocidade < VELOCIDADE_MINIMA) {
            throw new OperacaoTransporteException(
                    String.format("Exercicio04.Trem não pode frear abaixo de %d km/h. Tentativa: %d km/h",
                            VELOCIDADE_MINIMA, novaVelocidade)
            );
        }

        velocidadeAtual = novaVelocidade;
        System.out.printf("Exercicio04.Trem da linha '%s' freou para %d km/h (-%d km/h)%n",
                linha, velocidadeAtual, decremento);
    }

    @Override
    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    @Override
    public String getTipo() {
        return "Exercicio04.Trem: " + linha;
    }

    @Override
    public String toString() {
        return String.format("Exercicio04.Trem linha '%s' - Velocidade: %d km/h", linha, velocidadeAtual);
    }
}