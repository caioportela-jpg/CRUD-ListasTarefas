package service;

import model.Tarefa;
import repository.TarefaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Responsável pela camada de serviço (Business Logic Layer).
 * Gerencia as regras de negócio e coordena as operações do Repository.
 */
public class TarefaService {
    private final TarefaRepository repository;

    /**
     * Injeção de dependência do repositório via construtor.
     * @param repository O repositório de tarefas.
     */
    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    /**
     * Cria e cadastra uma nova tarefa.
     * @param titulo Título da tarefa.
     * @param descricao Descrição da tarefa.
     * @param dataConclusao Data de conclusão.
     * @return A tarefa criada.
     */
    public Tarefa cadastrarTarefa(String titulo, String descricao, LocalDate dataConclusao) {
        // Exemplo de regra de negócio: Título não pode ser vazio
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título da tarefa é obrigatório.");
        }
        Tarefa novaTarefa = new Tarefa(titulo, descricao, dataConclusao);
        return repository.save(novaTarefa);
    }

    /**
     * Lista todas as tarefas cadastradas.
     * @return Uma lista de tarefas.
     */
    public List<Tarefa> listarTarefas() {
        return repository.findAll();
    }

    /**
     * Atualiza os dados de uma tarefa existente.
     * @param id ID da tarefa a ser atualizada.
     * @param novoTitulo Novo título.
     * @param novaDescricao Nova descrição.
     * @param novaDataConclusao Nova data de conclusão.
     * @return A tarefa atualizada (Optional).
     */
    public Optional<Tarefa> atualizarTarefa(int id, String novoTitulo, String novaDescricao, LocalDate novaDataConclusao) {
        Optional<Tarefa> tarefaExistente = repository.findById(id);

        if (tarefaExistente.isPresent()) {
            // Cria uma nova instância com o mesmo ID, mas com os novos dados
            // Usamos a mesma instância do repository.update() para simular o comportamento de alteração
            Tarefa tarefaParaAtualizar = tarefaExistente.get();
            if (novoTitulo != null && !novoTitulo.trim().isEmpty()) {
                tarefaParaAtualizar.setTitulo(novoTitulo);
            }
            if (novaDescricao != null) {
                tarefaParaAtualizar.setDescricao(novaDescricao);
            }
            if (novaDataConclusao != null) {
                tarefaParaAtualizar.setDataConclusao(novaDataConclusao);
            }

            return repository.update(tarefaParaAtualizar);

        }
        return Optional.empty();
    }

    /**
     * Exclui uma tarefa pelo seu ID.
     * @param id ID da tarefa a ser excluída.
     * @return true se excluída, false caso contrário.
     */
    public boolean excluirTarefa(int id) {
        return repository.delete(id);
    }
}