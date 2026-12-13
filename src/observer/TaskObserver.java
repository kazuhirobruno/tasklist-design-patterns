package src.observer;

import src.domain.Task;

public interface TaskObserver {
  void update(Task task, EnumEventObserver event);
}
