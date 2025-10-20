package com.jtc.p1;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name ="login" , urlPatterns = "/mylogin.jtc")
public class LoginServlet extends HttpServlet {
   public void init(ServletConfig sc) {
	   System.out.println("init method");
   }
   public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{
	   RequestDispatcher rd1 = req.getRequestDispatcher("header.jsp");
	   rd1.include(req, res);
	   RequestDispatcher rd2 = req.getRequestDispatcher("home.jsp");
	   rd2.include(req, res);
	   
	   String user = req.getParameter("myusername");
	   String pass = req.getParameter("mypassword");
	   
	   String userShow = "<h2>UserName " + user + "</h2>";
	   String passShow = "<h2>Password  " + pass + "</h2>";
	   res.setContentType("text/html");
	   PrintWriter out = res.getWriter();
	   out.println(userShow);
	   out.println(passShow);
	   
	   RequestDispatcher rd3 = req.getRequestDispatcher("footer.jsp");
	   rd3.include(req, res);
	   
   }
}
