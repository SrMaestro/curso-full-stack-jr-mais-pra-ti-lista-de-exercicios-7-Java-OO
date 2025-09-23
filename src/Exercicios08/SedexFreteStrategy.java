package Exercicios08;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SedexFreteStrategy implements FreteStrategy {
    private final BigDecimal base = new BigDecimal("20.00");
    private final BigDecimal perKg = new BigDecimal("5.00");

    @Override
    public BigDecimal calcular(Pedido pedido) {
        BigDecimal peso = pedido.getPesoKg() == null ? BigDecimal.ZERO : pedido.getPesoKg();
        BigDecimal valor = base.add(perKg.multiply(peso));

        // Exemplo de ajuste por região (prefixo do CEP)
        String cep = CepValidator.normalizeAndValidate(pedido.getCepDestino());
        int prefix = Integer.parseInt(cep.substring(0, 2));
        if (prefix >= 30 && prefix <= 59) {
            // pequena sobretaxa para regiões mais distantes (exemplo)
            valor = valor.add(new BigDecimal("10.00"));
        }

        return valor.setScale(2, RoundingMode.HALF_UP);
    }
}
