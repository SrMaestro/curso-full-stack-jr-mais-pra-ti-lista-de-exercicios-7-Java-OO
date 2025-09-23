package Exercicio01;

class DescontoInvalidoException extends RuntimeException {
    public DescontoInvalidoException(String mensagem) {
        super(mensagem);
    }
}

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    // Construtor
    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        setNome(nome);
        setPreco(preco);
        setQuantidadeEmEstoque(quantidadeEmEstoque);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    // Setters com validações
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
        this.nome = nome.trim();
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.preco = preco;
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("Quantidade em estoque não pode ser negativa");
        }
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    // Método para aplicar desconto
    public void aplicarDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 50) {
            throw new DescontoInvalidoException(
                    "Desconto inválido: " + porcentagem + "%. O desconto deve estar entre 0% e 50%."
            );
            // Alternativa usando IllegalArgumentException:
            // throw new IllegalArgumentException("Desconto inválido: " + porcentagem + "%. O desconto deve estar entre 0% e 50%.");
        }

        double desconto = this.preco * (porcentagem / 100);
        this.preco = this.preco - desconto;
    }

    @Override
    public String toString() {
        return String.format("Exercicio01.Produto: %s | Preço: R$ %.2f | Estoque: %d unidades",
                nome, preco, quantidadeEmEstoque);
    }
}