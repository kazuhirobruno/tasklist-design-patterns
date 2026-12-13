package src.priority;

import java.time.LocalDateTime;

public class HighPriority implements Priority {
  private final String name = "HIGH";

  @Override
  public LocalDateTime defineSla(LocalDateTime createdAt) {
    return createdAt.plusDays(1);
  }

  @Override
  public boolean shouldNotifyManager() {
    return true;
  }

  @Override
  public String getName() {
    return this.name;
  }
}
