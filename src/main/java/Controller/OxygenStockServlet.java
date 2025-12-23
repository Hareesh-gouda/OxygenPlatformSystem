package Controller;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;

import Dao.OxygenStockDAO;
import Model.OxygenStock;
import Model.User;

@WebServlet("/oxygen")
public class OxygenStockServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        OxygenStock stock = new OxygenStock();
        stock.setSupplierId(user.getUserId());
        stock.setOxygenType(req.getParameter("oxygenType"));
        stock.setQuantity(Integer.parseInt(req.getParameter("quantity")));
        stock.setPrice(Double.parseDouble(req.getParameter("price")));

        new OxygenStockDAO().addStock(stock);

        res.sendRedirect("supplierStock.jsp");
    }
}
