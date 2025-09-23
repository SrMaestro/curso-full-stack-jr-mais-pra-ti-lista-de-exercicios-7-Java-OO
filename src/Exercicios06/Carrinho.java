package Exercicios06;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public final class Carrinho {
    private final List<ItemCarrinho> itens;
    private final double percentualDesconto; // 0 a 30

    // Construtor privado - usar métodos estáticos para criar
    private Carrinho(List<ItemCarrinho> itens, double percentualDesconto) {
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        this.percentualDesconto = percentualDesconto;
    }

    // Carrinho vazio
    public static Carrinho criar() {
        return new Carrinho(new ArrayList<>(), 0.0);
    }

    // Carrinho com itens
    public static Carrinho criar(List<ItemCarrinho> itens) {
        return new Carrinho(itens, 0.0);
    }

    // Getters
    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }

    public int getTotalItens() {
        return itens.stream().mapToInt(ItemCarrinho::getQuantidade).sum();
    }

    public Dinheiro getSubtotal() {
        return itens.stream()
                .map(ItemCarrinho::getSubtotal)
                .reduce(new Dinheiro(BigDecimal.ZERO, Moeda.BRL), Dinheiro::adicionar);
    }

    public Dinheiro getDesconto() {
        if (percentualDesconto == 0) {
            return new Dinheiro(BigDecimal.ZERO, Moeda.BRL);
        }
        return getSubtotal().aplicarDesconto(percentualDesconto);
    }

    public Dinheiro getTotal() {
        return getSubtotal().subtrair(getDesconto());
    }

    // Operações que retornam novo carrinho
    public Carrinho adicionarItem(ItemCarrinho novoItem) {
        if (novoItem == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }

        List<ItemCarrinho> novosItens = new ArrayList<>(this.itens);

        // Verificar se o produto já existe no carrinho
        Optional<ItemCarrinho> itemExistente = novosItens.stream()
                .filter(item -> item.getProduto().equals(novoItem.getProduto()))
                .findFirst();

        if (itemExistente.isPresent()) {
            // Atualizar quantidade
            int novaQuantidade = itemExistente.get().getQuantidade() + novoItem.getQuantidade();
            ItemCarrinho itemAtualizado = new ItemCarrinho(novoItem.getProduto(), novaQuantidade);

            novosItens.remove(itemExistente.get());
            novosItens.add(itemAtualizado);
        } else {
            // Adicionar novo item
            novosItens.add(novoItem);
        }

        return new Carrinho(novosItens, this.percentualDesconto);
    }

    public Carrinho removerItem(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Exercicio01.Produto não pode ser nulo");
        }

        List<ItemCarrinho> novosItens = this.itens.stream()
                .filter(item -> !item.getProduto().equals(produto))
                .collect(Collectors.toList());

        return new Carrinho(novosItens, this.percentualDesconto);
    }

    public Carrinho atualizarQuantidade(Produto produto, int novaQuantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("Exercicio01.Produto não pode ser nulo");
        }
        if (novaQuantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }

        List<ItemCarrinho> novosItens = new ArrayList<>(this.itens);

        Optional<ItemCarrinho> itemExistente = novosItens.stream()
                .filter(item -> item.getProduto().equals(produto))
                .findFirst();

        if (itemExistente.isPresent()) {
            novosItens.remove(itemExistente.get());
            novosItens.add(new ItemCarrinho(produto, novaQuantidade));
        }

        return new Carrinho(novosItens, this.percentualDesconto);
    }

    public Carrinho aplicarCupom(double percentualDesconto) {
        if (percentualDesconto < 0 || percentualDesconto > 30) {
            throw new IllegalArgumentException("Desconto deve estar entre 0% e 30%");
        }

        return new Carrinho(this.itens, percentualDesconto);
    }

    public Carrinho removerCupom() {
        return new Carrinho(this.itens, 0.0);
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public boolean contemProduto(Produto produto) {
        return itens.stream().anyMatch(item -> item.getProduto().equals(produto));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== CARRINHO DE COMPRAS ===\n");

        if (itens.isEmpty()) {
            sb.append("Carrinho vazio\n");
        } else {
            itens.forEach(item -> sb.append("• ").append(item).append("\n"));
        }

        sb.append("Subtotal: ").append(getSubtotal()).append("\n");

        if (percentualDesconto > 0) {
            sb.append(String.format("Desconto (%d%%): -%s\n",
                    (int) percentualDesconto, getDesconto()));
        }

        sb.append("TOTAL: ").append(getTotal()).append("\n");
        sb.append("Total de itens: ").append(getTotalItens());

        return sb.toString();
    }

    // equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Carrinho carrinho = (Carrinho) o;
        return Double.compare(percentualDesconto, carrinho.percentualDesconto) == 0 &&
                Objects.equals(itens, carrinho.itens);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itens, percentualDesconto);
    }
}