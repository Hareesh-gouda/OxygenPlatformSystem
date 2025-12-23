<form action="login" method="post">
    Email: <input type="email" name="email" required><br><br>
    Password: <input type="password" name="password" required><br><br>
    <input type="submit" value="Login">
</form>

<%
    String msg = request.getParameter("msg");
    if (msg != null) {
%>
<p style="color:red;"><%= msg %></p>
<% } %>
