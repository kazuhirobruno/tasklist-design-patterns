package src.priority;

import java.time.LocalDateTime;

public class CriticPriority implements Priority {
  private final String name = "CRITIC";

  @Override
  public LocalDateTime defineSla(LocalDateTime createdAt) {
    return createdAt.plusHours(2);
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
