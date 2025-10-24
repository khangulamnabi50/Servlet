package com.jtc.servlet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name ="SearchBooks" , urlPatterns = "/SearchBooks.jtc")
public class SearchBooksServlet extends HttpServlet{
  public void service (HttpServletRequest req, HttpServletResponse res ) throws ServletException, IOException {
	// 1 Collect the Data
	  String cat  = req.getParameter("category");
	  System.out.println(cat);
	  
    // 2 Processing request
	  HttpSession session = req.getSession();
	  session.setAttribute("CAT", cat);
	  
	  // mycart code
	  
	  List<String> mycart = (List<String>)session.getAttribute("MyCart");
	  if(mycart == null) {
		  mycart = new ArrayList<>();
		  session.setAttribute("MyCart", mycart);
	  }
	  
	  List<String> blist = new ArrayList<>();
	  String msg = "";
	  String page = "";
	  
	  if (cat == null || cat.length()==0) {
		  msg = "please Select catagory";
		  req.setAttribute("MSG",msg);
		  page = "index.jsp";
	  }
	  
	  else if(cat.equals("JAVA")){
		  blist.add("Core Java8");
		  blist.add("Core Java9");
		  blist.add("Core Java10");
		  blist.add("Core Java11");
		  session.setAttribute("BooksList",blist);
		  page = "ShowBooks.jsp";
	  }
	  
	  else if(cat.equals("WEB")){
		  blist.add("Core WEB1");
		  blist.add("Core WEB2");
		  blist.add("Core WEB3");
		  blist.add("Core WEB4");
		  session.setAttribute("BooksList",blist);
		  page = "ShowBooks.jsp";
	  }
	  
	  else if(cat.equals("PYTHON")) {
		  msg = "No Books in this category" + cat;
		  req.setAttribute("MSG",msg);
		  page = "index.jsp";
		  
	  }
	  
	  RequestDispatcher rd = req.getRequestDispatcher(page);
	  rd.forward(req,res); 
	  
  }
}
