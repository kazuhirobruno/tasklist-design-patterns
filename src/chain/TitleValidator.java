package src.chain;

import src.domain.Task;

public class TitleValidator extends TaskValidator {

  @Override
  public void validate(Task task) {
    if (task.getName() == null || task.getName().isBlank()) {
      throw new IllegalArgumentException("Nome de tarefa inexistente ou não atribuído.");
    }

    validateNext(task);
  }

}
