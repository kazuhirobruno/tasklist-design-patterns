package src.priority;

import java.time.LocalDateTime;

public class MediumPriority implements Priority {
  private final String name = "MEDIUM";

  @Override
  public LocalDateTime defineSla(LocalDateTime createdAt) {
    return createdAt.plusDays(3);
  }

  @Override
  public boolean shouldNotifyManager() {
    return false;
  }

  @Override
  public String getName() {
    return this.name;
  }
}
