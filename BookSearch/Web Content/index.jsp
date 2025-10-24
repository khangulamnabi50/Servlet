<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <h1>Welcome To JTC</h1>
  <h2>Search Books</h2>
  
  <form action="SearchBooks.jtc" method ="get">
  <font color = "red" size "5">${MSG}</font>
  <table>
   <tr>
    <td> Select category</td>
   </tr>
   
   <tr>
     <td> <select name  = "category">
        <option value ="">Select category</option>
         <option value ="JAVA">Java Prog</option>
         <option value ="WEB">WEB Prog</option>
          <option value ="PYTHON">Python Prog</option>
     </select>
     
     </td>
   </tr>
   <tr>
    <td><input type = "submit" value = "Show Books"/></td>
   </tr>
  
  
  </table>
  
  
  
  
  </form>
</body>
</html>