package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Dao.UserDAO;
import Dao.SupplierDAO;
import Model.User;
import Model.Supplier;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();
        User user = dao.login(email, password);

        // ❌ Invalid login
        if (user == null) {
            response.sendRedirect("login.jsp?msg=Invalid Credentials");
            return;
        }

        // ✅ Valid login
        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        // 🔹 SUPPLIER FLOW
        if ("SUPPLIER".equals(user.getRole())) {

            SupplierDAO sdao = new SupplierDAO();
            Supplier s = sdao.getSupplierByUserId(user.getUserId());

            if (s == null) {
                response.sendRedirect("supplierProfile.jsp");
                return;
            } else {
                response.sendRedirect("supplierDashboard.jsp");
                return;
            }
        }

        // 🔹 CUSTOMER FLOW
        if ("CUSTOMER".equals(user.getRole())) {
            response.sendRedirect("oxygenList.jsp");
            return;
        }

        // 🔹 ADMIN FLOW (optional)
        if ("ADMIN".equals(user.getRole())) {
            response.sendRedirect("adminDashboard.jsp");
            return;
        }
    }
}
