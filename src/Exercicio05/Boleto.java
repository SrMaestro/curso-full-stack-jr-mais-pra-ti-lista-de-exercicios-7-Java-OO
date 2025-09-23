package Exercicio05;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Boleto extends FormaPagamento {
    private String codigoBarras;
    private LocalDate dataVencimento;

    public Boleto(String codigoBarras, LocalDate dataVencimento) {
        super("Exercicio05.Boleto Bancário");
        this.codigoBarras = codigoBarras;
        this.dataVencimento = dataVencimento;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando boleto bancário...");

        // Validar código de barras (deve ter 44 ou 47 dígitos)
        if (codigoBarras == null || !codigoBarras.matches("\\d{44}|\\d{47}")) {
            throw new PagamentoInvalidoException(
                    "Código de barras inválido. Deve conter 44 ou 47 dígitos.");
        }

        // Validar data de vencimento
        if (dataVencimento == null) {
            throw new PagamentoInvalidoException("Data de vencimento não pode ser nula.");
        }

        if (dataVencimento.isBefore(LocalDate.now())) {
            throw new PagamentoInvalidoException("Exercicio05.Boleto vencido. Data de vencimento: " +
                    dataVencimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }

        System.out.println("✅ Validação do boleto aprovada");
    }

    @Override
    public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PagamentoInvalidoException("Valor do pagamento deve ser positivo.");
        }

        // Simular geração do boleto
        System.out.println("📄 Gerando boleto bancário...");
        System.out.println("Código de barras: " + codigoBarras);
        System.out.println("Data de vencimento: " +
                dataVencimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Valor: R$ " + valor);
        System.out.println("Exercicio05.Boleto gerado com sucesso! Pague em qualquer agência bancária.");
    }

    @Override
    public String toString() {
        return "Exercicio05.Boleto Bancário - Vencimento: " +
                dataVencimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
                " - Código: " + codigoBarras.substring(0, 10) + "...";
    }
}