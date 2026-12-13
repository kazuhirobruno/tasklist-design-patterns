package src.observer;

import src.domain.Task;
import src.priority.Priority;

public class ManagerAlertObserver implements TaskObserver {

  @Override
  public void update(Task task, EnumEventObserver event) {
    Priority priority = task.getPriority();

    if (priority.shouldNotifyManager()) {
      System.out.println(
          "Avisando o gestor. Tipo de prioridade: " + priority.getName()
              + ". Evento ocorrido: " + event
              + ". Nome da tarefa: " + task.getName()
              + ". Usuário responsável: " + task.getUser()
              + ". Id da tarefa: " + task.getId()
              + ".");
    }
  }
}
