package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.ToDoDAO;
import dao.ToDoDAOImpl;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            String email = request.getParameter("email");
            String pass = request.getParameter("pass");

            ToDoDAO dao = ToDoDAOImpl.getInstance();
            int regid = dao.login(email, pass);

            if (regid > 0) {
                HttpSession session = request.getSession();
                session.setAttribute("regid", regid);
                session.setAttribute("fullname", dao.getFLNameByRegID(regid));

                response.sendRedirect("ViewTasks.jsp");
            } else {
                out.println("<h3 style='color:red;'>Invalid email or password!</h3>");
                out.println("<a href='Login.jsp'>Try again</a>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
