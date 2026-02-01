package Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Login Response</title>");
        out.println("</head>");
        out.println("<body>");
        
        if (password.length() < 8) {
            out.println("<h1>Weak Password</h1>");
            out.println("<p>Hello " + username + ", your password is weak. Try a strong one.</p>");
            out.println("<p>Your password must be at least 8 characters long for security.</p>");
            out.println("<a href='login.html'>Try Again</a>");
            out.println("<br><br>");
            out.println("<a href='index.jsp'>Home</a>");
        } else {
            out.println("<h1>Login Successful</h1>");
            out.println("<p>Welcome " + username + "</p>");
            out.println("<p>You have successfully logged in with a strong password!</p>");
            out.println("<a href='login.html'>Login Again</a>");
            out.println("<br><br>");
            out.println("<a href='index.jsp'>Home</a>");
        }
        
        out.println("</body>");
        out.println("</html>");
    }
}