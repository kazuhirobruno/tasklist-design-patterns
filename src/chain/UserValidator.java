package src.chain;

import src.domain.Task;

public class UserValidator extends TaskValidator {

  @Override
  public void validate(Task task) {
    if (task.getUser() == null || task.getUser().isBlank()) {
      throw new IllegalArgumentException("Usuário inexistente ou não atribuído.");
    }

    validateNext(task);
  }
}
