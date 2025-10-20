<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   
   <h1>
     Hello
     <% 
     Object obj = request.getAttribute("UN");
     if(obj != null){
    	 out.print(obj);
     }
     %>
   </h1>
   <h1>Welcome to JTC Home</h1>  

</body>
</html>