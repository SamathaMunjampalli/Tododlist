package servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import beans.Register;
import dao.ToDoDAO;
import dao.ToDoDAOImpl;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            String fname = request.getParameter("fname");
            String lname = request.getParameter("lname");
            String email = request.getParameter("email");
            String pass = request.getParameter("pass");
            String mobileStr = request.getParameter("mobile");
            String address = request.getParameter("address");

            long mobile = 0;
            try {
                if (mobileStr != null && !mobileStr.trim().isEmpty()) {
                    mobile = Long.parseLong(mobileStr.trim());
                }
            } catch (NumberFormatException nfe) {
                mobile = 0;
            }

            Register reg = new Register(0, fname, lname, email, pass, mobile, address);
            ToDoDAO dao = ToDoDAOImpl.getInstance();
            int status = dao.register(reg);

            if (status > 0) {
                response.sendRedirect("Login.jsp");
            } else {
                out.println("<h3 style='color:red;'>Registration Failed. Please try again.</h3>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
