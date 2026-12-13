package src.status;

public interface Status {
  Status nextState();

  Status previousState();

  String getName();

  boolean isFinal();
}
