
package gympacks;

import java.sql.*;
import java.io.*;
import javax.servlet.http.*;
import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.*;

import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/Sahil")

public class login extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String username = req.getParameter("usernames");
        String password = req.getParameter("pass");

        String sql = "SELECT password_hash FROM gym WHERE username=?";

        try (Connection con = DBclass.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next() &&
                    BCrypt.checkpw(password, rs.getString("password_hash"))) {

                    RequestDispatcher rd =
                            req.getRequestDispatcher("/Dietplan.jsp");

                    rd.forward(req, res);

                } else {

                    out.println("<script>");
                    out.println("alert('Invalid username or password');");
                    out.println("window.location='login.jsp';");
                    out.println("</script>");
                }
            }

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    
}}