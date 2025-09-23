package Exercicios08;

import java.util.regex.Pattern;

public class CepValidator {
    // aceita 12345678 ou 12345-678
    private static final Pattern CEP_PATTERN = Pattern.compile("^\\d{5}-?\\d{3}$");

    /**
     * Normaliza e valida o CEP. Retorna CEP sem hífen (8 dígitos).
     * Lança CepInvalidoException se inválido.
     */
    public static String normalizeAndValidate(String cep) {
        if (cep == null) {
            throw new CepInvalidoException("CEP não pode ser nulo");
        }
        String cleaned = cep.trim();
        if (!CEP_PATTERN.matcher(cleaned).matches()) {
            throw new CepInvalidoException("Formato de CEP inválido: " + cep);
        }
        return cleaned.replace("-", "");
    }
}
