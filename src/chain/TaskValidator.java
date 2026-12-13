package src.chain;

import src.domain.Task;

public abstract class TaskValidator {
  private TaskValidator next;

  public TaskValidator linkWith(TaskValidator next) {
    this.next = next;
    return next;
  }

  public abstract void validate(Task task);

  protected void validateNext(Task task) {
    if (next != null) {
      next.validate(task);
    }
  }
}