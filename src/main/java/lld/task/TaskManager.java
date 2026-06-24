package lld.task;

import java.util.List;
import java.util.UUID;

public class TaskManager {
    private final TaskRepository taskRepository;
    private final SortingStrategy  sortingStrategy;
    public TaskManager(TaskRepository taskRepository, SortingStrategy sortingStrategy) {
        this.taskRepository = taskRepository;
        this.sortingStrategy = sortingStrategy;
    }

    public Task getTaskById(String id){
        return taskRepository.getById(id);
    }

    public void addTask(Long priority, String description){
        Task currentTask = new Task(UUID.randomUUID().toString(), priority, description);
        taskRepository.save(currentTask);
    }

    public Boolean delete(String id){
        return taskRepository.delete(id);
    }

    public void modifyPriority(String id, Long priority){
        Task currentTask = taskRepository.getById(id);
        currentTask.setPriority(priority);
        taskRepository.save(currentTask);
    }

    public List<Task> getIncompletedTasks(){
        List<Task> taskList = taskRepository.getIncompleteTasks();
        return sortingStrategy.sort(taskList);
    }
}
