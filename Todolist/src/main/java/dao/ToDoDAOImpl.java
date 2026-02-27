package dao;

import java.sql.*;
import java.util.*;
import beans.Register;
import beans.Task;
import factory.DBConn;

public class ToDoDAOImpl implements ToDoDAO {

    Connection con;
    Statement stmt;
    PreparedStatement pstmtInsertReg, pstmtInsertTask, pstmtInsertTaskPk, pstmtUpdateTaskPk;
    ResultSet rs;
    static ToDoDAO toDoDAO;

    private ToDoDAOImpl() {
        try {
            con = DBConn.getConn();
            stmt = con.createStatement();

            pstmtInsertReg = con.prepareStatement(
                "INSERT INTO register (fname, lname, email, pass, mobile, address) VALUES (?, ?, ?, ?, ?, ?)"
            );
            pstmtInsertTask = con.prepareStatement("INSERT INTO tasks VALUES (?, ?, ?, ?, ?)");
            pstmtInsertTaskPk = con.prepareStatement("INSERT INTO taskid_pks VALUES (?, ?)");
            pstmtUpdateTaskPk = con.prepareStatement("UPDATE taskid_pks SET taskid=? WHERE regid=?");

            System.out.println("✅ ToDoDAOImpl initialized successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ToDoDAO getInstance() {
        if (toDoDAO == null)
            toDoDAO = new ToDoDAOImpl();
        return toDoDAO;
    }

    @Override
    public int register(Register reg) {
        int status = 0;
        try {
            pstmtInsertReg.setString(1, reg.getFname());
            pstmtInsertReg.setString(2, reg.getLname());
            pstmtInsertReg.setString(3, reg.getEmail());
            pstmtInsertReg.setString(4, reg.getPass());
            pstmtInsertReg.setLong(5, reg.getMobile());
            pstmtInsertReg.setString(6, reg.getAddress());

            status = pstmtInsertReg.executeUpdate();

            if (status == 1)
                System.out.println("✅ Registered: " + reg.getEmail());
            else
                System.out.println("❌ Registration failed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public int login(String email, String pass) {
        int regId = 0;
        try {
            rs = stmt.executeQuery("SELECT regid FROM register WHERE email='" + email + "' AND pass='" + pass + "'");
            if (rs.next()) {
                regId = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return regId;
    }

    @Override
    public boolean addTask(Task task, int regid) {
        boolean flag = false;
        int taskId = 0;
        boolean isNew = true;

        try {
            rs = stmt.executeQuery("SELECT taskid FROM taskid_pks WHERE regid=" + regid);
            if (rs.next()) {
                isNew = false;
                taskId = rs.getInt(1);
            }
            taskId++;

            con.setAutoCommit(false);

            pstmtInsertTask.setInt(1, taskId);
            pstmtInsertTask.setString(2, task.getTaskName());
            pstmtInsertTask.setString(3, task.getTaskDate());
            pstmtInsertTask.setInt(4, task.getTaskStatus());
            pstmtInsertTask.setInt(5, task.getTaskregid());
            int i = pstmtInsertTask.executeUpdate();

            int j = 0;
            if (isNew) {
                pstmtInsertTaskPk.setInt(1, regid);
                pstmtInsertTaskPk.setInt(2, taskId);
                j = pstmtInsertTaskPk.executeUpdate();
            } else {
                pstmtUpdateTaskPk.setInt(1, taskId);
                pstmtUpdateTaskPk.setInt(2, regid);
                j = pstmtUpdateTaskPk.executeUpdate();
            }

            if (i == 1 && j == 1) {
                con.commit();
                flag = true;
                System.out.println("✅ Task added successfully");
            } else {
                con.rollback();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    @Override
    public List<Task> findAllTasksByRegId(int regid) {
        List<Task> taskList = new ArrayList<>();
        try {
            rs = stmt.executeQuery("SELECT * FROM tasks WHERE regid=" + regid);
            while (rs.next()) {
                taskList.add(new Task(
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getInt(4),
                    rs.getInt(5)
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return taskList;
    }

    @Override
    public boolean markTaskCompleted(int regid, int taskid) {
        boolean flag = false;
        try {
            int i = stmt.executeUpdate("UPDATE tasks SET taskstatus=3 WHERE regid=" + regid + " AND taskid=" + taskid);
            if (i == 1) {
                flag = true;
                System.out.println("✅ Task completed: " + taskid);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    @Override
    public String getFLNameByRegID(int regId) {
        String flname = "";
        try {
            rs = stmt.executeQuery("SELECT fname, lname FROM register WHERE regid=" + regId);
            if (rs.next()) {
                flname = rs.getString(1) + " " + rs.getString(2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flname;
    }
}
