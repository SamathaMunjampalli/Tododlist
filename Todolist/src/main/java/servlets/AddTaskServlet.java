package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import beans.Task;
import dao.ToDoDAO;
import dao.ToDoDAOImpl;

@WebServlet("/AddTaskServlet")
public class AddTaskServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("regid") == null) {
                response.sendRedirect("Login.jsp");
                return;
            }

            int regid = (int) session.getAttribute("regid");
            String taskName = request.getParameter("taskName");
            String taskDate = request.getParameter("taskDate");

            Task task = new Task(0, taskName, taskDate, 1, regid); // 1 = pending
            ToDoDAO dao = ToDoDAOImpl.getInstance();

            if (dao.addTask(task, regid)) {
                response.sendRedirect("ViewTasksServlet");
            } else {
                out.println("<h3 style='color:red;'>Failed to add task!</h3>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
