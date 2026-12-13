import java.util.List;
import java.util.Scanner;

import src.board.BoardFacade;
import src.domain.Task;
import src.priority.CriticPriority;
import src.priority.HighPriority;
import src.priority.LowPriority;
import src.priority.MediumPriority;
import src.priority.Priority;

public class Main {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    BoardFacade board = BoardFacade.getBoard();
    boolean running = true;

    while (running) {
      printMenu();
      System.out.print("Escolha uma opção: ");

      try {
        int option = Integer.parseInt(scanner.nextLine());
        long id;

        switch (option) {
          case 1:
            System.out.println("Criando nova tarefa!");
            System.out.println("Digite o nome da tarefa:");
            String taskName = scanner.nextLine();
            System.out.println("Digite a descrição da tarefa:");
            String description = scanner.nextLine();
            System.out.println("Digite o nome do usuário:");
            String username = scanner.nextLine();
            Priority priority = selectPriority(scanner);
            board.createTask(taskName, description, username, priority);
            System.out.println("Tarefa criada com sucesso!");
            System.out.println("----------------------------------------");
            break;
          case 2:
            System.out.println("Digite o ID da tarefa que deseja avançar no board:");
            id = Long.parseLong(scanner.nextLine());
            board.advanceStatusTask(id);
            System.out.println("Tarefa movida para frente com sucesso!");
            System.out.println("----------------------------------------");
            break;
          case 3:
            System.out.println("Digite o ID da tarefa que deseja retroceder no board:");
            id = Long.parseLong(scanner.nextLine());
            board.rollbackStatusTask(id);
            System.out.println("Tarefa movida para trás com sucesso!");
            System.out.println("----------------------------------------");
            break;
          case 4:
            System.out.println("Digite o ID da tarefa que deseja cancelar:");
            id = Long.parseLong(scanner.nextLine());
            board.cancelTask(id);
            System.out.println("Tarefa cancelada com sucesso!");
            System.out.println("----------------------------------------");
            break;
          case 5:
            System.out.println("Digite o ID da tarefa que deseja alterar a prioridade:");
            id = Long.parseLong(scanner.nextLine());
            Priority newPriority = selectPriority(scanner);
            board.changeTaskPriority(id, newPriority);
            System.out.println("Tarefa alterada com sucesso!");
            System.out.println("----------------------------------------");

            break;
          case 6:
            System.out.println("Digite o ID da tarefa que deseja buscar:");
            id = Long.parseLong(scanner.nextLine());
            Task task = board.getTaskById(id);
            System.out.println("----------------------------------------");
            printTask(task);
            break;
          case 7:
            System.out.println("Buscando todas as tarefas do board...");
            List<Task> list = board.getAllTasks();
            if (list.isEmpty()) {
              System.out.println("Nenhuma tarefa cadastrada no board.");
            } else {
              System.out.println("----------------------------------------");
              for (Task t : list) {
                printTask(t);
              }
            }
            break;
          case 0:
            running = false;
            System.out.println("Encerrando o board...");
            break;
          default:
            System.out.println("Opção inválida! Tente novamente.");
        }
      } catch (NumberFormatException e) {
        System.out.println("Erro: Digite apenas números válidos.");
      } catch (IllegalArgumentException | IllegalStateException e) {
        System.out.println("Operação bloqueada: " + e.getMessage());
      }
    }

    scanner.close();
  }

  private static void printMenu() {
    System.out.println("\n========= TASK BOARD =========");
    System.out.println("1 - Criar nova tarefa");
    System.out.println("2 - Avançar status da tarefa");
    System.out.println("3 - Retroceder status da tarefa");
    System.out.println("4 - Cancelar tarefa");
    System.out.println("5 - Alterar prioridade da tarefa");
    System.out.println("6 - Buscar tarefa por ID");
    System.out.println("7 - Listar todas as tarefas");
    System.out.println("0 - Sair");
    System.out.println("==============================");
  }

  private static Priority selectPriority(Scanner scanner) {
    System.out.println("Selecione a prioridade (1-CRITIC | 2-HIGH | 3-MEDIUM | 4-LOW): ");
    int choice = Integer.parseInt(scanner.nextLine());

    switch (choice) {
      case 1:
        return new CriticPriority();
      case 2:
        return new HighPriority();
      case 3:
        return new MediumPriority();
      case 4:
        return new LowPriority();
      default:
        throw new IllegalArgumentException("Prioridade inválida.");
    }
  }

  private static void printTask(Task task) {
    System.out.println("ID: " + task.getId() + " | Tarefa: " + task.getName());
    System.out.println("Descrição: " + task.getDescription());
    System.out.println("Responsável: " + task.getUser());
    System.out
        .println("Status: " + task.getStatus().getName() + " | Prioridade: " + task.getPriority().getName());
    System.out.println("Criada em: " + task.getStartsAt());
    System.out.println("Prazo SLA: " + task.getSlaEndTime());
    System.out.println("Encerrada em: " + (task.getEndsAt() != null ? task.getEndsAt() : "Em aberto"));
    System.out.println("----------------------------------------");
  }
}