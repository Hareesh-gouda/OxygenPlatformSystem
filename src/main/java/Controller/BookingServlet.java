package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Dao.BookingDAO;
import Model.Booking;
import Model.User;

@WebServlet("/book")
	public class BookingServlet extends HttpServlet {

	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {

	        User user = (User) request.getSession().getAttribute("user");
	        if (user == null) {
	            response.sendRedirect("login.jsp");
	            return;
	        }

	        int stockId = Integer.parseInt(request.getParameter("stockId"));
	        int quantity = Integer.parseInt(request.getParameter("quantity"));

	        Booking b = new Booking();
	        b.setUserId(user.getUserId());
	        b.setStockId(stockId);
	        b.setQuantity(quantity);
	        b.setStatus("PENDING");

	        BookingDAO dao = new BookingDAO();
	        dao.createBooking(b);

	        response.sendRedirect("oxygenList.jsp?msg=Booked Successfully");
	    }
	}



