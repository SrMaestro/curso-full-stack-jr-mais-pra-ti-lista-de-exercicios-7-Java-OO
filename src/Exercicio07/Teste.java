package Exercicio07;

import java.util.List;
import java.util.Optional;

public class Teste {
    public static void main(String[] args) {
        IRepository<Produto, Integer> produtoRepo = new InMemoryRepository<>();

        produtoRepo.salvar(new Produto(1, "Caneta", 1.5));
        produtoRepo.salvar(new Produto(2, "Caderno", 12.0));

        System.out.println("Todos produtos: " + produtoRepo.listarTodos());

        Optional<Produto> p = produtoRepo.buscarPorId(2);
        p.ifPresent(prod -> System.out.println("Encontrado: " + prod));

        // tentativa de remover id inexistente -> lança EntidadeNaoEncontradaException
        try {
            produtoRepo.remover(99);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        }

        // demonstrando que listarTodos devolve lista imutável
        List<Produto> lista = produtoRepo.listarTodos();
        try {
            lista.add(new Produto(3, "Borracha", 0.5)); // lança UnsupportedOperationException
        } catch (UnsupportedOperationException ex) {
            System.out.println("Lista é imutável: não é possível modificar diretamente.");
        }
    }
}
