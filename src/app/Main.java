package app;

import repository.TarefaRepository;
import service.TarefaService;
import model.Tarefa;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Classe Principal da aplicação (Presentation Layer).
 * Responsável por exibir o menu e interagir com o usuário,
 * delegando toda a lógica de negócio e persistência para as camadas Service e Repository.
 */
public class Main {
    // Formato de data padrão para a aplicação
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Scanner scanner = new Scanner(System.in);
    private static TarefaService tarefaService;

    public static void main(String[] args) {
        // Inicialização das camadas (Injeção de dependência manual)
        TarefaRepository repository = new TarefaRepository();
        tarefaService = new TarefaService(repository);

        // Mensagem de boas-vindas
        System.out.println("=========================================");
        System.out.println("  SISTEMA DE GERENCIAMENTO DE TAREFAS");
        System.out.println("=========================================");

        int opcao = -1;
        while (opcao != 5) {
            exibirMenu();
            try {
                // Leitura da opção e consumo da nova linha
                if (scanner.hasNextInt()) {
                    opcao = scanner.nextInt();
                    scanner.nextLine(); // Consumir a nova linha
                } else {
                    // Trata entrada não numérica
                    System.out.println("\nOPÇÃO INVÁLIDA: Por favor, digite um número.");
                    scanner.nextLine(); // Limpa o buffer
                    continue;
                }

                switch (opcao) {
                    case 1:
                        cadastrarTarefa();
                        break;
                    case 2:
                        listarTarefas();
                        break;
                    case 3:
                        atualizarTarefa();
                        break;
                    case 4:
                        excluirTarefa();
                        break;
                    case 5:
                        System.out.println("\nSaindo do sistema. Até logo!");
                        break;
                    default:
                        System.out.println("\nOpção inválida. Por favor, escolha uma opção entre 1 e 5.");
                }
            } catch (Exception e) {
                System.out.println("\nOCORREU UM ERRO INESPERADO: " + e.getMessage());
                // Garante que a aplicação continue rodando após um erro
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n-----------------------------------------");
        System.out.println("Escolha uma operação:");
        System.out.println("1. Cadastrar nova tarefa");
        System.out.println("2. Listar todas as tarefas");
        System.out.println("3. Atualizar tarefa existente");
        System.out.println("4. Excluir tarefa");
        System.out.println("5. Sair");
        System.out.print("Sua opção: ");
    }

    private static void cadastrarTarefa() {
        System.out.println("\n--- CADASTRO DE TAREFA ---");
        System.out.print("Título (obrigatório): ");
        String titulo = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        System.out.print("Data de Conclusão (formato dd/MM/yyyy): ");
        String dataStr = scanner.nextLine();

        try {
            LocalDate dataConclusao = LocalDate.parse(dataStr, DATE_FORMATTER);
            Tarefa novaTarefa = tarefaService.cadastrarTarefa(titulo, descricao, dataConclusao);
            System.out.printf("\nSUCESSO: Tarefa cadastrada! (ID: %d - Título: %s)\n", novaTarefa.getId(), novaTarefa.getTitulo());
        } catch (DateTimeParseException e) {
            System.out.println("\nERRO: Formato de data inválido. Use dd/MM/yyyy.");
        } catch (IllegalArgumentException e) {
            System.out.println("\nERRO: " + e.getMessage());
        }
    }

    private static void listarTarefas() {
        System.out.println("\n--- LISTA DE TAREFAS ---");
        List<Tarefa> tarefas = tarefaService.listarTarefas();

        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        tarefas.forEach(tarefa -> {
            System.out.println("-----------------------------------------");
            System.out.println(tarefa);
        });
        System.out.println("-----------------------------------------");
        System.out.printf("Total de tarefas: %d\n", tarefas.size());
    }

    private static void atualizarTarefa() {
        System.out.println("\n--- ATUALIZAÇÃO DE TAREFA ---");
        System.out.print("Digite o ID da tarefa a ser atualizada: ");
        int id;
        if (scanner.hasNextInt()) {
            id = scanner.nextInt();
            scanner.nextLine();
        } else {
            System.out.println("\nERRO: ID deve ser um número inteiro.");
            scanner.nextLine();
            return;
        }

        Optional<Tarefa> tarefaExistente = tarefaService.listarTarefas().stream()
                .filter(t -> t.getId() == id)
                .findFirst();

        if (tarefaExistente.isEmpty()) {
            System.out.printf("\nERRO: Tarefa com ID %d não encontrada.\n", id);
            return;
        }

        Tarefa t = tarefaExistente.get();
        System.out.println("\nTarefa atual: " + t);
        System.out.println("\n(Deixe em branco para manter o valor atual)");

        System.out.printf("Novo Título (%s): ", t.getTitulo());
        String novoTitulo = scanner.nextLine();
        if (novoTitulo.isEmpty()) novoTitulo = t.getTitulo();

        System.out.printf("Nova Descrição (%s): ", t.getDescricao());
        String novaDescricao = scanner.nextLine();
        if (novaDescricao.isEmpty()) novaDescricao = t.getDescricao();

        LocalDate novaDataConclusao = t.getDataConclusao();
        System.out.printf("Nova Data de Conclusão (%s) - formato dd/MM/yyyy: ", DATE_FORMATTER.format(t.getDataConclusao()));
        String novaDataStr = scanner.nextLine();

        if (!novaDataStr.isEmpty()) {
            try {
                novaDataConclusao = LocalDate.parse(novaDataStr, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("\nERRO: Formato de data inválido. A atualização falhou.");
                return;
            }
        }

        Optional<Tarefa> tarefaAtualizada = tarefaService.atualizarTarefa(id, novoTitulo, novaDescricao, novaDataConclusao);

        if (tarefaAtualizada.isPresent()) {
            System.out.printf("\nSUCESSO: Tarefa ID %d atualizada com sucesso!\n", id);
        } else {
            System.out.printf("\nERRO: Falha ao atualizar a tarefa ID %d.\n", id);
        }
    }

    private static void excluirTarefa() {
        System.out.println("\n--- EXCLUSÃO DE TAREFA ---");
        System.out.print("Digite o ID da tarefa a ser excluída: ");
        int id;
        if (scanner.hasNextInt()) {
            id = scanner.nextInt();
            scanner.nextLine();
        } else {
            System.out.println("\nERRO: ID deve ser um número inteiro.");
            scanner.nextLine();
            return;
        }

        if (tarefaService.excluirTarefa(id)) {
            System.out.printf("\nSUCESSO: Tarefa ID %d excluída com sucesso!\n", id);
        } else {
            System.out.printf("\nERRO: Tarefa com ID %d não encontrada.\n", id);
        }
    }
}