package com.jtc.p1;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "login", urlPatterns = {"/mylogin.jtc"})
public class LoginServlet extends HttpServlet {
   public void init(ServletConfig sc) {
	   System.out.println("init method");
   }
   
   public void service(HttpServletRequest req, HttpServletResponse res){
	   String un = req.getParameter("myusername");
	   String pw = req.getParameter("mypassword");
	   String page = "";
	   
	   if(un.equals(pw)) {
		   req.setAttribute("UN",un);
		   page = "home.jsp";
	   }else {
		   String msg = "Invalid Username Or Password";
		   req.setAttribute("MSG", msg);
		   page = "login.jsp";
	   }
	  
	   try {
		   RequestDispatcher rd = req.getRequestDispatcher(page);
		   rd.forward(req, res);
	   }catch(ServletException | IOException e) {
		   e.printStackTrace();
	   }
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
   }
}
