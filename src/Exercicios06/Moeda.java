package Exercicios06;

public enum Moeda {
    BRL("R$", "Real Brasileiro"),
    USD("US$", "Dólar Americano"),
    EUR("€", "Euro");

    private final String simbolo;
    private final String nome;

    Moeda(String simbolo, String nome) {
        this.simbolo = simbolo;
        this.nome = nome;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public String getNome() {
        return nome;
    }
}