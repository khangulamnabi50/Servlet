package com.jtc.p1;


import java.io.IOException;
import java.io.PrintWriter;
import java.rmi.ServerException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "hai" , urlPatterns = "/hai.jtc", loadOnStartup = 2)
public class HaiServlet extends HttpServlet{
   public void init(ServletConfig sc) {
	   System.out.println("servlet initialize");
   }
   public void service(HttpServletRequest req, HttpServletResponse res) throws IOException {
	   System.out.println("Service in HaiServlet");
	   
	   res.setContentType("text/html");
		  PrintWriter out = res.getWriter();
			out.print("<h3> Hai Servlet Run</h3>");
   }
   
   public void destroy() {
	   System.out.println("Destroy in HaiService");
   }
   
}