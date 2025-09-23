package Exercicio07;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRepository<T extends Identificavel<ID>, ID> implements IRepository<T, ID> {

    private final Map<ID, T> store = new ConcurrentHashMap<>();

    @Override
    public T salvar(T entidade) {
        Objects.requireNonNull(entidade, "entidade não pode ser nula");
        ID id = entidade.getId();
        Objects.requireNonNull(id, "id não pode ser nulo");
        store.put(id, entidade);
        return entidade;
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<T> listarTodos() {
        // devolve cópia imutável para garantir que chamador não altere o conteúdo interno
        return Collections.unmodifiableList(new ArrayList<>(store.values()));
    }

    @Override
    public void remover(ID id) {
        if (store.remove(id) == null) {
            throw new EntidadeNaoEncontradaException("Entidade com id " + id + " não encontrada");
        }
    }
}
