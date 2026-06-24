package lld.task;

public class Task {

    private String id;
    private Long priority;
    private TaskStatus status;
    private String description;



    public Task(String id, Long priority, String description) {
        this.id = id;
        this.priority = priority;
        this.description = description;
        this.status = TaskStatus.TODO;
    }

    public String getId() {
        return id;
    }

    public Long getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setPriority(Long priority) {
        this.priority = priority;
    }

    public void execute(){
        status = TaskStatus.COMPLETED;
        System.out.println("Executing task " + id);
    }
}
