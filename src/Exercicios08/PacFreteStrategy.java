package Exercicios08;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PacFreteStrategy implements FreteStrategy {
    private final BigDecimal base = new BigDecimal("10.00");
    private final BigDecimal perKg = new BigDecimal("3.00");

    @Override
    public BigDecimal calcular(Pedido pedido) {
        BigDecimal peso = pedido.getPesoKg() == null ? BigDecimal.ZERO : pedido.getPesoKg();
        BigDecimal valor = base.add(perKg.multiply(peso));

        // exemplo sem sobretaxa por região (mais barato, mais lento)
        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}
