package Exercicio05;

import Exercicio05.FormaPagamento;

import java.math.BigDecimal;

public class Pix extends FormaPagamento {
    private String chavePix;
    private String tipoChave; // CPF, email, telefone, aleatória

    public Pix(String chavePix, String tipoChave) {
        super("PIX");
        this.chavePix = chavePix;
        this.tipoChave = tipoChave;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        System.out.println("Validando chave PIX...");

        if (chavePix == null || chavePix.trim().isEmpty()) {
            throw new PagamentoInvalidoException("Chave PIX não pode ser vazia.");
        }

        // Validar conforme o tipo de chave
        switch (tipoChave.toLowerCase()) {
            case "cpf":
                if (!chavePix.matches("\\d{11}")) {
                    throw new PagamentoInvalidoException("CPF inválido. Deve conter 11 dígitos.");
                }
                break;

            case "email":
                if (!chavePix.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                    throw new PagamentoInvalidoException("Email inválido.");
                }
                break;

            case "telefone":
                if (!chavePix.matches("\\+55\\d{10,11}")) {
                    throw new PagamentoInvalidoException("Telefone inválido. Use o formato +55DDDNUMERO.");
                }
                break;

            case "aleatoria":
                if (!chavePix.matches("[A-Za-z0-9]{32}")) {
                    throw new PagamentoInvalidoException("Chave aleatória inválida. Deve ter 32 caracteres.");
                }
                break;

            default:
                throw new PagamentoInvalidoException("Tipo de chave PIX inválido: " + tipoChave);
        }

        System.out.println("✅ Validação do PIX aprovada");
    }

    @Override
    public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PagamentoInvalidoException("Valor do pagamento deve ser positivo.");
        }

        if (valor.compareTo(new BigDecimal("10000")) > 0) {
            throw new PagamentoInvalidoException("Limite PIX excedido. Valor máximo: R$ 10.000,00");
        }

        // Simular processamento PIX (rápido)
        System.out.println("🔐 Processando transação PIX...");
        System.out.println("Chave: " + chavePix + " (" + tipoChave + ")");
        System.out.println("Transferindo R$ " + valor + " instantaneamente...");

        // PIX é sempre instantâneo
        System.out.println("✅ Transferência PIX realizada com sucesso!");
    }

    @Override
    public String toString() {
        return "PIX - Chave: " + chavePix + " (" + tipoChave + ")";
    }
}