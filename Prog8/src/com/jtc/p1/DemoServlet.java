package com.jtc.p1;

import java.rmi.ServerException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DemoServlet extends HttpServlet {
  public void init(ServletConfig config) {
	  System.out.println("Init(.........)");
	  String email = config.getInitParameter("email");
	  String city = config.getInitParameter("city"); 
	  System.out.println(email);
	  System.out.println(city);
	  
	  System.out.println("##########\n");
	  Enumeration<String> enms1 = config.getInitParameterNames();
	  List<String> configParam = Collections.list(enms1);
	  for(String configName : configParam) {
		  String pvalue = config.getInitParameter(configName);
		  System.out.println(configName + "  " + pvalue);
	  }
	  
	  System.out.println("Context Parameter********\n");
	  
	  ServletContext  ctx = config.getServletContext();
	  String state = ctx.getInitParameter("state");
	  String country = ctx.getInitParameter("country");
	  String institute = config.getInitParameter("institute");
	  System.out.println(state);
	  System.out.println(country);
	  System.out.println(institute);
	  System.out.println("*********\n");
	  
	  Enumeration<String> enms2 = ctx.getInitParameterNames();
	  List<String> ctxParam = Collections.list(enms2);
	  for(String pname : ctxParam) {
		  String pvalue = ctx.getInitParameter(pname);
		  System.out.println(pname + "  " + pvalue);
	  }
	  
	  
  }
  
  public void service(HttpServletRequest req , HttpServletResponse res) {
	  System.out.println("Service Method");
	// 1. Collect the Request param..
	  
	  String name = req.getParameter("fname");
	  String phone = req.getParameter("fphone");
	  System.out.println(name);
	  System.out.println(phone);
	  System.out.println("2##########");
	  
	  Enumeration<String> enms = req.getParameterNames();
	  List<String> paramNames1 = Collections.list(enms);
	  
	 for(String pname : paramNames1){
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
