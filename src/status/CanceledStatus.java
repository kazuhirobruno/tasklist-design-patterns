package src.status;

public class CanceledStatus implements Status {
  private final String name = "CANCELED";

  @Override
  public Status nextState() {
    throw new IllegalStateException("Tarefa cancelada. Não pode ter status avançado.");
  }

  @Override
  public Status previousState() {
    throw new IllegalStateException("Tarefa cancelada. Não pode ter status retrocedido.");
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
