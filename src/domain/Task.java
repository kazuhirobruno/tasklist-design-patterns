package src.domain;

import java.time.LocalDateTime;

import src.priority.Priority;
import src.status.CanceledStatus;
import src.status.Status;
import src.status.ToDoStatus;

public class Task {
  private static long nextId = 1L;
  private long id;
  private LocalDateTime startsAt;
  private LocalDateTime slaEndTime;
  private LocalDateTime endsAt;
  private Priority priority;
  private String name;
  private String description;
  private String user;
  private Status status;
  private boolean slaAlert;

  public Task(Priority priority, String name, String description, String user) {
    this.startsAt = LocalDateTime.now();
    this.priority = priority;
    this.name = name;
    this.description = description;
    this.user = user;
    this.status = new ToDoStatus();
    this.id = Task.nextId++;
    this.slaAlert = false;
    this.slaEndTime = this.priority.defineSla(this.startsAt);
  }

  public long getId() {
    return id;
  }

  public LocalDateTime getStartsAt() {
    return startsAt;
  }

  public LocalDateTime getSlaEndTime() {
    return slaEndTime;
  }

  public LocalDateTime getEndsAt() {
    return endsAt;
  }

  public Priority getPriority() {
    return priority;
  }

  public String getName() {
    return name;
  }

  public String getDescription() {
    return description;
  }

  public String getUser() {
    return user;
  }

  public Status getStatus() {
    return status;
  }

  public boolean getSlaAlert() {
    return slaAlert;
  }

  public void advanceStatus() {
    Status next = this.status.nextState();
    if (next.isFinal()) {
      this.endsAt = LocalDateTime.now();
    }
    this.status = next;
  }

  public void rollbackStatus() {
    Status previous = this.status.previousState();
    this.status = previous;
    this.endsAt = null;
  }

  public void cancelStatus() {
    this.status = new CanceledStatus();
  }

  public void changePriority(Priority newPriority) {
    this.priority = newPriority;
    this.slaEndTime = newPriority.defineSla(this.startsAt);
  }
}
