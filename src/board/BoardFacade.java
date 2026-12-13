package src.board;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import src.chain.DescriptionValidator;
import src.chain.TaskValidator;
import src.chain.TitleValidator;
import src.chain.UserValidator;
import src.domain.Task;
import src.observer.EnumEventObserver;
import src.observer.ManagerAlertObserver;
import src.observer.TaskObserver;
import src.priority.Priority;

public class BoardFacade {
  private final static BoardFacade board = new BoardFacade();
  private TaskValidator validator;
  private TaskObserver observer;
  private List<Task> taskList;

  private BoardFacade() {
    this.validator = new UserValidator();
    this.validator.linkWith(new TitleValidator()).linkWith(new DescriptionValidator());
    this.taskList = new ArrayList<Task>();
    this.observer = new ManagerAlertObserver();
  };

  public static BoardFacade getBoard() {
    return board;
  }

  public void createTask(String name, String description, String user, Priority priority) {
    Task task = new Task(priority, name, description, user);
    this.validator.validate(task);
    taskList.add(task);
    this.observer.update(task, EnumEventObserver.TASK_CREATED);
  }

  public Task getTaskById(long id) {
    for (Task task : taskList) {
      if (task.getId() == id) {
        return task;
      }
    }

    throw new IllegalArgumentException("Task não encontrada.");
  }

  public void advanceStatusTask(long id) {
    Task task = getTaskById(id);
    task.advanceStatus();
    this.observer.update(task, EnumEventObserver.STATUS_CHANGED);
  }

  public void rollbackStatusTask(long id) {
    Task task = getTaskById(id);
    task.rollbackStatus();
    this.observer.update(task, EnumEventObserver.STATUS_CHANGED);
  }

  public void cancelTask(long id) {
    Task task = getTaskById(id);
    task.cancelStatus();
    this.observer.update(task, EnumEventObserver.STATUS_CHANGED);
  }

  public void changeTaskPriority(long id, Priority priority) {
    Task task = getTaskById(id);
    task.changePriority(priority);
    this.observer.update(task, EnumEventObserver.PRIORITY_CHANGED);
  }

  public List<Task> getAllTasks() {
    return Collections.unmodifiableList(taskList);
  }
}
