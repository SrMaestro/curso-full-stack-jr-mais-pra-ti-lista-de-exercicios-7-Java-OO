package Exercicio07;

import java.util.Objects;

public class Funcionario implements Identificavel<Integer> {
    private final Integer id;
    private String nome;
    private String cargo;

    public Funcionario(Integer id, String nome, String cargo) {
        this.id = Objects.requireNonNull(id, "id não pode ser nulo");
        this.nome = nome;
        this.cargo = cargo;
    }

    @Override
    public Integer getId() {
        return id;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    @Override
    public String toString() {
        return "Exercicios03.Funcionario{id=" + id + ", nome='" + nome + "', cargo='" + cargo + "'}";
    }
}
