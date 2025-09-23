package Exercicios08;

import java.math.BigDecimal;

@FunctionalInterface
public interface FreteStrategy {
    /**
     * Calcula o valor do frete para o pedido.
     * @param pedido pedido (contém cep, peso, valor total, etc)
     * @return valor do frete (BigDecimal, com escala de 2 casas)
     */
    BigDecimal calcular(Pedido pedido);
}
