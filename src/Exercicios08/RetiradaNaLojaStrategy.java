package Exercicios08;

import java.math.BigDecimal;

public class RetiradaNaLojaStrategy implements FreteStrategy {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        // retirada na loja => frete zero
        return BigDecimal.ZERO.setScale(2);
    }
}