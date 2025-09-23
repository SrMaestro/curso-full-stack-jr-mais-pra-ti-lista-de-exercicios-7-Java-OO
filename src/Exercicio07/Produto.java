package Exercicio07;

import java.util.Objects;

public class Produto implements Identificavel<Integer> {
    private final Integer id;
    private String nome;
    private double preco;

    public Produto(Integer id, String nome, double preco) {
        this.id = Objects.requireNonNull(id, "id não pode ser nulo");
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public Integer getId() {
        return id;
    }

    // getters e setters (se necessário)
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return "Exercicio01.Produto{id=" + id + ", nome='" + nome + "', preco=" + preco + "}";
    }
}
