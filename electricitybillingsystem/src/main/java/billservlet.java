
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/BillServlet")
public class billservlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String customerId = request.getParameter("customerid");
        String customerName = request.getParameter("customername");
        int units = Integer.parseInt(request.getParameter("units"));

        double amount;

        if(units <= 100)
            amount = units * 2;
        else if(units <= 300)
            amount = units * 3;
        else
            amount = units * 5;
        try {
        	

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/electricitydb",
                    "root",
                    "3668");

            PreparedStatement ps =
                    con.prepareStatement(
                    "INSERT INTO bills VALUES(?,?,?,?)");

            ps.setString(1, customerId);
            ps.setString(2, customerName);
            ps.setInt(3, units);
            ps.setDouble(4, amount);

            ps.executeUpdate();
            System.out.println("Data inserted successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Electricity Bill</h1>");
        out.println("<h3>Customer ID: " + customerId + "</h3>");
        out.println("<h3>Customer Name: " + customerName + "</h3>");
        out.println("<h3>Units Consumed: " + units + "</h3>");
        out.println("<h2>Total Bill: ₹" + amount + "</h2>");
        out.println("</body></html>");
    }
}