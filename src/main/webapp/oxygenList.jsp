<%@ page import="java.util.*" %>
<%@ page import="Dao.OxygenStockDAO" %>
<%@ page import="Model.OxygenStock" %>

<%
    OxygenStockDAO dao = new OxygenStockDAO();
    List<OxygenStock> list = dao.getAllStock();
%>

<html>
<head>
    <title>Available Oxygen</title>
</head>
<body>

<h2>Available Oxygen Stock</h2>

<table border="1" cellpadding="10">
    <tr>
        <th>Oxygen Type</th>
        <th>Quantity</th>
        <th>Price</th>
        <th>Action</th>
    </tr>

<%
    for (OxygenStock o : list) {
%>
    <tr>
        <td><%= o.getOxygenType() %></td>
        <td><%= o.getQuantity() %></td>
        <td><%= o.getPrice() %></td>
        <td>
            <form action="book" method="post">
                <input type="hidden" name="stockId" value="<%= o.getStockId() %>">
                <input type="number" name="quantity" required min="1">
                <input type="submit" value="Book">
            </form>
        </td>
    </tr>
<%
    }
%>

</table>

</body>
</html>
