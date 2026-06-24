package lld.task;

import java.util.List;

public class SortByPriorityStrategy implements SortingStrategy {
    public List<Task> sort(List<Task> taskList) {
        taskList.sort((o1, o2) -> o2.getPriority().compareTo(o1.getPriority()));
        return taskList;
    }
}
