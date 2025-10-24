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

@WebServlet(name ="addToCart" , urlPatterns = "/addToCart.jtc")
public class addToCartServlet extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		// 1 Collecting the Data
		String bname = req.getParameter("bname");
		System.out.println(bname);
		String page = "ShowBooks.jsp";
		HttpSession session = req.getSession();
		List<String> mycart = (List<String>)session.getAttribute("MyCart");
		mycart.add(bname);
		session.setAttribute("MyCart", mycart);
		System.out.println(mycart);
		  RequestDispatcher rd = req.getRequestDispatcher(page);
		  rd.forward(req,res); 
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
