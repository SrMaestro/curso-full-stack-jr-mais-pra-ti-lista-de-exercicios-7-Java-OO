package Exercicio05;

import java.math.BigDecimal;

public class CartaoCredito extends FormaPagamento {
    private String numeroCartao;
    private String nomeTitular;
    private String dataValidade;
    private String cvv;

    public CartaoCredito(String numeroCartao, String nomeTitular, String dataValidade, String cvv) {
        super("Cartão de Crédito");
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.dataValidade = dataValidade;
        this.cvv = cvv;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando cartão de crédito...");

        // Validar número do cartão (deve ter 16 dígitos)
        if (numeroCartao == null || !numeroCartao.matches("\\d{16}")) {
            throw new PagamentoInvalidoException("Número do cartão inválido. Deve conter 16 dígitos.");
        }

        // Validar nome do titular
        if (nomeTitular == null || nomeTitular.trim().isEmpty() || nomeTitular.trim().length() < 3) {
            throw new PagamentoInvalidoException("Nome do titular inválido.");
        }

        // Validar data de validade (formato MM/AA)
        if (dataValidade == null || !dataValidade.matches("(0[1-9]|1[0-2])/[0-9]{2}")) {
            throw new PagamentoInvalidoException("Data de validade inválida. Use o formato MM/AA.");
        }

        // Validar CVV (3 ou 4 dígitos)
        if (cvv == null || !cvv.matches("\\d{3,4}")) {
            throw new PagamentoInvalidoException("CVV inválido. Deve conter 3 ou 4 dígitos.");
        }

        System.out.println("✅ Validação do cartão aprovada");
    }

    @Override
    public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PagamentoInvalidoException("Valor do pagamento deve ser positivo.");
        }

        if (valor.compareTo(new BigDecimal("5000")) > 0) {
            throw new PagamentoInvalidoException("Limite excedido. Valor máximo: R$ 5000,00");
        }

        // Simular processamento
        System.out.println("Processando pagamento no cartão " +
                numeroCartao.substring(0, 4) + "****" + numeroCartao.substring(12));
        System.out.println("Autorizando transação de R$ " + valor + "...");

        // Simular possível falha aleatória (apenas para demonstração)
        if (Math.random() < 0.1) { // 10% de chance de falha
            throw new PagamentoInvalidoException("Transação recusada pela operadora do cartão.");
        }

        System.out.println("💳 Transação aprovada com sucesso!");
    }

    @Override
    public String toString() {
        return "Cartão de Crédito - Titular: " + nomeTitular +
                " - Cartão: " + numeroCartao.substring(0, 4) + "****" + numeroCartao.substring(12);
    }
}