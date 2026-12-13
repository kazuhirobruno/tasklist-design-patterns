package src.status;

public class InProgressStatus implements Status {
  private final String name = "IN_PROGRESS";

  @Override
  public Status nextState() {
    return new DoneStatus();
  }

  @Override
  public Status previousState() {
    return new ToDoStatus();
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public boolean isFinal() {
    return false;
  }
}
