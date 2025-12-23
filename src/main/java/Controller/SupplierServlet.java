package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Dao.SupplierDAO;
import Model.Supplier;
import Model.User;

@WebServlet("/supplier")
public class SupplierServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        Supplier s = new Supplier();
        s.setUserId(user.getUserId());
        s.setCompanyName(request.getParameter("companyName"));
        s.setAddress(request.getParameter("address"));
        s.setContactNumber(request.getParameter("contact"));
        s.setCity(request.getParameter("city"));

        SupplierDAO dao = new SupplierDAO();
        dao.addSupplier(s);

        response.sendRedirect("supplierDashboard.jsp");
    }
}

