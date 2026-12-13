package src.status;

public class DoneStatus implements Status {
  private final String name = "DONE";

  @Override
  public Status nextState() {
    throw new IllegalStateException("Tarefa finalizada. Não pode ter status avançado.");
  }

  @Override
  public Status previousState() {
    return new InProgressStatus();
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public boolean isFinal() {
    return true;
  }
}
