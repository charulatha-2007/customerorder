package order;

import jakarta.servlet.ServletException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class order
 */
@WebServlet("/order")
public class order extends HttpServlet {
	Connection con;

    // init()
    public void init() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/orderdb?useSSL=false&serverTimezone=UTC",
                "root",
                "root"
            );

            System.out.println("DB CONNECTED");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // service()
    public void service(ServletRequest request, ServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (con == null) {
            out.println("<h3>Database not connected</h3>");
            return;
        }

        try {
            String name = request.getParameter("name");
            String item = request.getParameter("item");
            int quantity = Integer.parseInt(
                    request.getParameter("quantity"));

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO orders(customer_name,item,quantity) VALUES (?,?,?)");

            ps.setString(1, name);
            ps.setString(2, item);
            ps.setInt(3, quantity);

            ps.executeUpdate();

            out.println("<h2>Order Placed Successfully</h2>");
            out.println("<p><b>Name:</b> " + name + "</p>");
            out.println("<p><b>Item:</b> " + item + "</p>");
            out.println("<p><b>Quantity:</b> " + quantity + "</p>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error Occurred</h3>");
        }
    }

    // destroy()
    public void destroy() {
        try {
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}