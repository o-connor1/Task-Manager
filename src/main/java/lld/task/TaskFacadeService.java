package lld.task;

import java.util.List;
import java.util.UUID;

public class TaskFacadeService {
    private final TaskManager taskManager;
    private final TaskExecutionService taskExecutionService;

    public TaskFacadeService(TaskManager taskManager, TaskExecutionService taskExecutionService) {
        this.taskManager = taskManager;
        this.taskExecutionService = taskExecutionService;
    }

    public Task getTaskById(String id){
        return taskManager.getTaskById(id);
    }

    public void addTask(Long priority, String description){
        taskManager.addTask(priority, description);
    }

    public Boolean delete(String id){
        return taskManager.delete(id);
    }

    public void modifyPriority(String id, Long priority){
        taskManager.modifyPriority(id, priority);
    }

    public void execute(String id) {
        taskExecutionService.execute(id);
    }

    public List<Task> getIncompletedTasks(){
        return taskManager.getIncompletedTasks();
    }
}
