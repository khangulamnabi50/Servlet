<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@ page import = "java.util.List" %>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <h1>Welocme to JTC Book Store</h1>
  <h2>Books Available in this ${CAT} category</h2>
  
  <div>
    <form action="showMyCart.jtc">
      <input type = "submit" value = "show MyCart" />
    </form>
  </div>
  
  <table>
  
  <tr>
    <th>S.No</th>
    <th>Book Name</th>
    <th>Price</th>
    <th>Discount</th>
    <th>Action</th>
</tr>
    <%
    Object obj = session.getAttribute("BooksList");
    if(obj != null){
    	List<String> booksList = (List<String>)obj;
    	int count = 1;
    	for(String bname : booksList){
    %>		
    
    <tr>
     <td><%=count++%></td>
     <td><%=bname%></td>
     <td>500</td>
     <td>10% off</td>
     
     <td>
        <form action="addToCart.jtc">
          <input  type = "hidden" name = "bname" value = "<%=bname%>"/>
          <input type = "submit" value = "Add To Cart"/>
        
        </form>
     
     </td>
    </tr>
    <% 
    	}
    }
    %>
  </table>
 
  
</body>
</html>