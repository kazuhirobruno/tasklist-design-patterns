package src.priority;

import java.time.LocalDateTime;

public class LowPriority implements Priority {
  private final String name = "LOW";

  @Override
  public LocalDateTime defineSla(LocalDateTime createdAt) {
    return createdAt.plusDays(7);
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
