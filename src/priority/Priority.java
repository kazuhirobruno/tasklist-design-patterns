package src.priority;

import java.time.LocalDateTime;

public interface Priority {
  LocalDateTime defineSla(LocalDateTime createdAt);

  boolean shouldNotifyManager();

  public String getName();
}
