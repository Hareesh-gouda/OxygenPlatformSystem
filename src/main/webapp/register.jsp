<form action="register" method="post">
    Name: <input type="text" name="name" required><br><br>
    Email: <input type="email" name="email" required><br><br>
    Password: <input type="password" name="password" required><br><br>

    Role:
    <select name="role">
        <option value="CUSTOMER">Customer</option>
        <option value="SUPPLIER">Supplier</option>
    </select><br><br>

    <input type="submit" value="Register">
</form>

<%
    String msg = request.getParameter("msg");
    if (msg != null) {
%>
<p style="color:red;"><%= msg %></p>
<% } %>
