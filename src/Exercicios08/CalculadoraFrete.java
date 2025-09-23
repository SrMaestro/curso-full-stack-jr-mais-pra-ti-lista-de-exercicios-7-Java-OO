package Exercicios08;

import java.math.BigDecimal;

public class CalculadoraFrete {
    private final RegionValidator regionValidator;

    public CalculadoraFrete(RegionValidator regionValidator) {
        this.regionValidator = regionValidator;
    }

    /**
     * Valida CEP/região e delega o cálculo para a estratégia configurada no Pedido.
     */
    public BigDecimal calcular(Pedido pedido) {
        // valida formato e normaliza
        String cepNormalized = CepValidator.normalizeAndValidate(pedido.getCepDestino());

        // valida região/atendimento
        if (!regionValidator.isServiceable(cepNormalized)) {
            throw new CepInvalidoException("CEP não atendido (região fora do escopo): " + pedido.getCepDestino());
        }

        FreteStrategy strategy = pedido.getFreteStrategy();
        if (strategy == null) {
            throw new IllegalStateException("Nenhuma estratégia de frete configurada no pedido");
        }

        // delega cálculo
        BigDecimal valorFrete = strategy.calcular(pedido);
        // normaliza escala monetária
        return valorFrete.setScale(2, java.math.RoundingMode.HALF_UP);
    }
}
