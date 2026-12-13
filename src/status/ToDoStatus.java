package src.status;

public class ToDoStatus implements Status {
  private final String name = "TO_DO";

  @Override
  public Status nextState() {
    return new InProgressStatus();
  }

  @Override
  public Status previousState() {
    throw new IllegalStateException("Tarefa em estágio inicial. Não pode ter status retrocedido.");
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
