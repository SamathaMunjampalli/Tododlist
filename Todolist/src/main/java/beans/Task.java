package beans;

public class Task {
    private int taskId;
    private String taskName;
    private String taskDate;
    private int taskStatus;
    private int taskregid;

    public Task() {}

    public Task(int taskId, String taskName, String taskDate, int taskStatus, int taskregid) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDate = taskDate;
        this.taskStatus = taskStatus;
        this.taskregid = taskregid;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskDate() {
        return taskDate;
    }

    public void setTaskDate(String taskDate) {
        this.taskDate = taskDate;
    }

    public int getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(int taskStatus) {
        this.taskStatus = taskStatus;
    }

    public int getTaskregid() {
        return taskregid;
    }

    public void setTaskregid(int taskregid) {
        this.taskregid = taskregid;
    }
}
