package com.jtc.p1;

import java.rmi.ServerException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DemoServlet extends HttpServlet {
  public void init(ServletConfig config) {
	  System.out.println("Init(.........)");
  }
  
  public void service(HttpServletRequest req , HttpServletResponse res) {
	  System.out.println("Service Method");
	  // 1 Collect the Request Param
	  String fname = req.getParameter("fname");
	  String femail = req.getParameter("femail");
	  String phone = req.getParameter("phone");
	 System.out.println("1st method to show data on console\n");
	  System.out.println(fname);
	  System.out.println(femail);
	  System.out.println(phone);
	  
	 System.out.println("2nd method to show data on console\n");
	 
	 Enumeration<String> enms = req.getParameterNames();
	 List<String> paramNames1 = Collections.list(enms);
	 for(String pname : paramNames1) {
		 String pvalues = req.getParameter(pname);
		 System.out.println(pname +" " + pvalues );
	 }
	 
	 System.out.println("3rd method to show data on console\n");
	 
	 Map<String ,String []> paramMap = req.getParameterMap();
	 Set<String> paramNames2 = paramMap.keySet();
	 for(String pname : paramNames2) {
		 String pvalues[] = paramMap.get(pname);
		 System.out.println(pname + "  " + pvalues[0]);
	 }
	 
  }
  
}
