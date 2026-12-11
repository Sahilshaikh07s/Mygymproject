package gympacks;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;

import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/Gym1")
public class signup extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String repass = req.getParameter("repassword");

        if (!password.equals(repass)) {
            out.println("Passwords do not match!");
            return;
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));

        String sql = "INSERT INTO gym(username, password_hash) VALUES (?, ?)";
        System.out.println("HOST: " + System.getenv("TIDB_HOST"));
        System.out.println("USER: " + System.getenv("TIDB_USER"));
        System.out.println("PASSWORD LENGTH: " + System.getenv("TIDB_PASSWORD").length());
        try (Connection con = DBclass.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hashedPassword);

            ps.executeUpdate();

            out.println("Registration Successful!");

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}