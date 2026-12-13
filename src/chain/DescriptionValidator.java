package src.chain;

import src.domain.Task;

public class DescriptionValidator extends TaskValidator {

  @Override
  public void validate(Task task) {
    if (task.getDescription() == null || task.getDescription().isBlank()) {
      throw new IllegalArgumentException("Descrição inexistente ou não atribuída.");
    }

    validateNext(task);
  }
}
