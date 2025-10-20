package com.jtc.servlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "register" , urlPatterns = "/myregister.jtc")
public class RegisterServlet extends HttpServlet {
  public void init(ServletConfig sc) {
	  System.out.println("servlet is initialize");
  }
  
  public void service(HttpServletRequest req , HttpServletResponse res ) throws IOException {
	  String fname = req.getParameter("fname");
	  String email = req.getParameter("email");
	  String phone = req.getParameter("phone");
	  String gender = req.getParameter("gender");
	  String timings = req.getParameter("timings");
	  String remarks = req.getParameter("remarks");
	  String [] mycourses =  req.getParameterValues("mycourses");
	  
	  System.out.println("------------\n");
		System.out.println(fname);
		System.out.println(email);
		System.out.println(phone);
		System.out.println(gender);
		System.out.println(timings);
		System.out.println(remarks);
		
		  for(String c : mycourses) {
			  System.out.println(c);
		  }
		  
		  // response
		  
		  res.setContentType("text/html");
		  PrintWriter out = res.getWriter();
			out.print("<h3> Your Registration is Done </h3>");
		  
  }
}
