package lld.task;

public class TaskExecutionService {
    private final  TaskRepository taskRepository;
    public TaskExecutionService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public void execute(String id) {
        Task task  = taskRepository.getById(id);
        task.execute();
        taskRepository.update(task);
    }
}
