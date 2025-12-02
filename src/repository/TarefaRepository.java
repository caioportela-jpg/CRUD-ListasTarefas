package repository;

import model.Tarefa;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Responsável pela camada de acesso a dados (Data Access Layer).
 * Segue o princípio da Responsabilidade Única (Single Responsibility).
 */
public class TarefaRepository {
    // Simulação de um banco de dados em memória.
    private final List<Tarefa> tarefas;

    public TarefaRepository() {
        this.tarefas = new ArrayList<>();
    }

    /**
     * Salva uma nova tarefa na lista (C - Create).
     * @param tarefa A tarefa a ser salva.
     * @return A tarefa salva.
     */
    public Tarefa save(Tarefa tarefa) {
        tarefas.add(tarefa);
        return tarefa;
    }

    /**
     * Retorna todas as tarefas (R - Read/List).
     * @return Uma lista de todas as tarefas.
     */
    public List<Tarefa> findAll() {
        return new ArrayList<>(tarefas); // Retorna uma cópia para evitar modificações externas
    }

    /**
     * Encontra uma tarefa pelo seu ID (R - Read/Find).
     * @param id O ID da tarefa.
     * @return Um Optional contendo a tarefa se encontrada, ou vazio.
     */
    public Optional<Tarefa> findById(int id) {
        return tarefas.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
    }

    /**
     * Atualiza uma tarefa existente (U - Update).
     * @param tarefaAtualizada A tarefa com novos dados, contendo o ID existente.
     * @return O Optional contendo a tarefa atualizada se o ID for encontrado, ou vazio.
     */
    public Optional<Tarefa> update(Tarefa tarefaAtualizada) {
        for (int i = 0; i < tarefas.size(); i++) {
            Tarefa tarefaExistente = tarefas.get(i);
            if (tarefaExistente.getId() == tarefaAtualizada.getId()) {
                // Atualiza os campos da tarefa existente
                tarefaExistente.setTitulo(tarefaAtualizada.getTitulo());
                tarefaExistente.setDescricao(tarefaAtualizada.getDescricao());
                tarefaExistente.setDataConclusao(tarefaAtualizada.getDataConclusao());
                return Optional.of(tarefaExistente);
            }
        }
        return Optional.empty();
    }

    /**
     * Exclui uma tarefa pelo seu ID (D - Delete).
     * @param id O ID da tarefa a ser excluída.
     * @return true se a tarefa foi excluída, false caso contrário.
     */
    public boolean delete(int id) {
        return tarefas.removeIf(t -> t.getId() == id);
    }
}