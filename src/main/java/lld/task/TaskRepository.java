package lld.task;

import java.util.List;

public interface TaskRepository {
    void save(Task task);
    void update(Task task);
    Boolean delete(String id);
    Task getById(String id);
    List<Task> getIncompleteTasks();
}
