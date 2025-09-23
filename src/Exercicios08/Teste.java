package Exercicios08;

import java.math.BigDecimal;

public class Teste {
    public static void main(String[] args) {
        RegionValidator regionValidator = new DefaultRegionValidator();
        CalculadoraFrete calculadora = new CalculadoraFrete(regionValidator);

        Pedido pedido = new Pedido(
                "PED-001",
                "01001-000",                 // CEP de destino (válido no exemplo)
                new BigDecimal("2.5"),       // peso em kg
                new BigDecimal("250.00")     // valor total do pedido
        );

        // 1) usar Sedex
        pedido.setFreteStrategy(new SedexFreteStrategy());
        System.out.println("Pedido: " + pedido);
        System.out.println("Frete (Sedex): " + calculadora.calcular(pedido));

        // 2) trocar para PAC em tempo de execução
        pedido.setFreteStrategy(new PacFreteStrategy());
        System.out.println("Frete (PAC): " + calculadora.calcular(pedido));

        // 3) aplicar estratégia promocional via lambda: frete grátis acima de X
        BigDecimal limiteFreteGratis = new BigDecimal("200.00");
        FreteStrategy promocaoFreteGratis = (p) -> {
            if (p.getValorTotal().compareTo(limiteFreteGratis) >= 0) {
                return BigDecimal.ZERO;
            }
            // fallback para PAC se abaixo do limite:
            return new PacFreteStrategy().calcular(p);
        };
        pedido.setFreteStrategy(promocaoFreteGratis);
        System.out.println("Frete (Promoção - frete grátis >= " + limiteFreteGratis + "): " + calculadora.calcular(pedido));

        // 4) Retirada na loja
        pedido.setFreteStrategy(new RetiradaNaLojaStrategy());
        System.out.println("Frete (Retirada na loja): " + calculadora.calcular(pedido));

        // 5) demonstração de CEP inválido -> dispara CepInvalidoException
        try {
            pedido.setCepDestino("ABC-XYZ"); // formato inválido
            // setamos alguma estratégia só para chegar no cálculo
            pedido.setFreteStrategy(new SedexFreteStrategy());
            System.out.println("Tentando calcular com CEP inválido...");
            calculadora.calcular(pedido);
        } catch (CepInvalidoException ex) {
            System.out.println("Exceção capturada: " + ex.getMessage());
        }
    }
}
