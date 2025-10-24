<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart</title>
</head>
<body>
<h1>${MSG}</h1>

<%
List<String> cart = (List<String>) session.getAttribute("MyCart");
if (cart != null && !cart.isEmpty()) {
%>
<table border="1" cellpadding="10">
<tr>
    <th>S.No</th>
    <th>Book Name</th>
</tr>
<%
    int count = 1;
    for (String b : cart) {
%>
<tr>
    <td><%=count++%></td>
    <td><%=b%></td>
</tr>
<%
    }
%>
</table>
<% } else { %>
<p>No items in your cart yet.</p>
<% } %>

<br>
<a href="index.jsp">Continue Shopping</a>

</body>
</html>
