package com.jtc.servlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "login" , urlPatterns = { "/login.jtc" , "/hello.jtc"})
public class LoginServlet extends HttpServlet {
	public LoginServlet() {
		System.out.println("constr in servlet");
	}
   public void init(ServletConfig sc) {
	   System.out.println("Servlet is initialize");
   }
   
   public void service (HttpServletRequest req , HttpServletResponse res) throws IOException {
	   
	   // 1 Collect input data
	   System.out.println("service method");
	   
	   String un = req.getParameter("username");
	   String pw = req.getParameter("mypassword");
	   
	   // 2 Process the Request and Preparing the Response
	   
	   String msg ="";
	   if(un.equals(pw)) {
		   msg = "<h2> Hello" + un + "</h2>";
		   msg = msg + "<h2> Login success Welcome to JTC</h2>";
	   }else {
		   msg = msg + "<h3> Login Failed </h3>";
	   }
	   
	   // 3 Send Response Bank to Client
	   
	   res.setContentType("text/html");
	   PrintWriter out = res.getWriter();
	   out.print(msg);
	   
   }
   
   public void destroy() {
	    System.out.println("Servlet destroyed");
	}

   
}
