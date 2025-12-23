import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

	
	@WebServlet("/driverTest")
	public class DriverTestServlet extends HttpServlet {
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	            throws IOException {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            resp.getWriter().println("Driver Loaded OK");
	        } catch (Exception e) {
	            e.printStackTrace(resp.getWriter());
	        }
	    }
	}



