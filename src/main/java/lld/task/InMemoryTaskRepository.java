package lld.task;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryTaskRepository implements TaskRepository {
    private ConcurrentHashMap<String, Task> taskMap = new ConcurrentHashMap<>();
    @Override
    public void save(Task task) {
        taskMap.put(task.getId(), task);
    }

    public void update(Task task){
        taskMap.put(task.getId(), task);
    }
    public Boolean delete(String id){
        if (taskMap.containsKey(id)){
            taskMap.remove(id);
            return true;
        }
        return false;
    }
    public Task getById(String id) {
        return taskMap.get(id);
    }

    public List<Task> getIncompleteTasks(){
        List<Task> incompleteTasks = new ArrayList<>();
        for(Task task : taskMap.values()){
            if (task.getStatus().equals(TaskStatus.IN_PROGRESS) || task.getStatus().equals(TaskStatus.TODO)){
                incompleteTasks.add(task);
            }
        }
        return incompleteTasks;
    }
}
