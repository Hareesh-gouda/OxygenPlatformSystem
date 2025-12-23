<%@ page import="java.util.*" %>
<%@ page import="Dao.OxygenStockDAO" %>
<%@ page import="Model.OxygenStock" %>
<%@ page import="Model.User" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    OxygenStockDAO dao = new OxygenStockDAO();
    List<OxygenStock> stockList = dao.getStockBySupplier(user.getUserId());
%>

<html>
<head>
    <title>My Oxygen Stock</title>
</head>
<body>

<h2>My Oxygen Stock</h2>

<table border="1" cellpadding="10">
    <tr>
        <th>Stock ID</th>
        <th>Oxygen Type</th>
        <th>Quantity</th>
        <th>Price</th>
    </tr>

    <%
        if (stockList.isEmpty()) {
    %>
        <tr>
            <td colspan="4">No stock added yet</td>
        </tr>
    <%
        } else {
            for (OxygenStock o : stockList) {
    %>
        <tr>
            <td><%= o.getStockId() %></td>
            <td><%= o.getOxygenType() %></td>
            <td><%= o.getQuantity() %></td>
            <td><%= o.getPrice() %></td>
        </tr>
    <%
            }
        }
    %>
</table>

<br>
<a href="supplierDashboard.jsp"> Back to Dashboard</a>

</body>
</html>

