package Exercicio05;

import java.math.BigDecimal;

public abstract class FormaPagamento {
    protected String descricao;

    public FormaPagamento(String descricao) {
        this.descricao = descricao;
    }

    // Método abstrato para validar os dados específicos do pagamento
    public abstract void validarPagamento() throws PagamentoInvalidoException;

    // Método abstrato para processar o pagamento
    public abstract void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException;

    // Método template que define o fluxo do pagamento
    public final void realizarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        System.out.println("\n--- Iniciando pagamento com " + descricao + " ---");
        System.out.println("Valor: R$ " + valor);

        validarPagamento();
        processarPagamento(valor);

        System.out.println("✅ Pagamento realizado com sucesso!");
    }

    public String getDescricao() {
        return descricao;
    }
}