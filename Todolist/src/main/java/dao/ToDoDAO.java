package dao;

import java.util.List;
import beans.Register;
import beans.Task;

public interface ToDoDAO {
    int register(Register reg);
    int login(String email, String pass);
    boolean addTask(Task task, int regid);
    List<Task> findAllTasksByRegId(int regid);
    boolean markTaskCompleted(int regid, int taskid);
    String getFLNameByRegID(int regId);
}
