package Exercicios08;

/**
 * Validação de região de exemplo.
 * Ajuste as regras conforme necessidade do negócio / tabela real de CEPs.
 */
public class DefaultRegionValidator implements RegionValidator {

    @Override
    public boolean isServiceable(String cepNormalized) {
        if (cepNormalized == null || cepNormalized.length() != 8) {
            return false;
        }
        // exemplo simples: verifica os dois primeiros dígitos (prefixo)
        int prefix = Integer.parseInt(cepNormalized.substring(0, 2)); // "01" -> 1

        // Exemplo de regra: atendemos prefixos de 01 a 59 (apenas para demo).
        // Em produção, substitua por mapa/ranges reais de CEP por região.
        return prefix >= 1 && prefix <= 59;
    }
}
