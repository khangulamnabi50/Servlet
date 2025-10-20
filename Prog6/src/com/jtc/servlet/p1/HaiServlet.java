package com.jtc.servlet.p1;

import java.rmi.ServerException;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "hello" , urlPatterns = "/hello.jtc" , loadOnStartup = 2 , initParams = {
		@WebInitParam(name = "email" , value = "khan@gmail.com")
})
public class HaiServlet extends HttpServlet {
   public void init(ServletConfig config) {
	   System.out.println("Init in HaiServlet");
   }
   
   public void service (HttpServletRequest req , HttpServletResponse res) {
	   System.out.println("Service in HaiServlet");
   }
   
   public void destroy() {
	   System.out.println("Destroy in HaiServlet");
   }
}