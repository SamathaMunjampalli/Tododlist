package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.ToDoDAO;
import dao.ToDoDAOImpl;

@WebServlet("/MarkTaskCompletedServlet")
public class MarkTaskCompletedServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("regid") == null) {
                response.sendRedirect("Login.jsp");
                return;
            }

            int regid = (int) session.getAttribute("regid");
            int taskid = Integer.parseInt(request.getParameter("taskid"));

            ToDoDAO dao = ToDoDAOImpl.getInstance();
            if (dao.markTaskCompleted(regid, taskid)) {
                response.sendRedirect("ViewTasksServlet");
            } else {
                response.getWriter().println("<h3 style='color:red;'>Failed to mark task completed!</h3>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
