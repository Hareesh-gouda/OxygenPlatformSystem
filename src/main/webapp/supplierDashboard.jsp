<%@ page import="Model.User" %>
<%
    User u = (User) session.getAttribute("user");
    if (u == null) {
        response.sendRedirect("login.jsp");
    }
%>

<h2>Welcome Supplier</h2>

<a href="addStock.jsp">Add Oxygen Stock</a><br><br>
<a href="viewBookings.jsp">View Bookings</a><br><br>
<a href="addOxygen.jsp"> Add Oxygen Stock</a><br><br>

<a href="supplierStock.jsp"> View My Oxygen Stock</a><br><br>

<a href="logout.jsp"> Logout</a>