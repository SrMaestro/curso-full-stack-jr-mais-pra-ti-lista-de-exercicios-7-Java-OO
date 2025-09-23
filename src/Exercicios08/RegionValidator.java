package Exercicios08;

public interface RegionValidator {
    /**
     * Informa se a região (identificada pelo CEP normalizado de 8 dígitos)
     * é atendida pelo serviço.
     */
    boolean isServiceable(String cepNormalized);
}