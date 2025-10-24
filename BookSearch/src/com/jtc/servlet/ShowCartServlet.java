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

@WebServlet(name ="showMyCart", urlPatterns = "/showMyCart.jtc")
public class ShowCartServlet extends HttpServlet {
 public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	 String page = "showCart.jsp";
	  HttpSession session = req.getSession();
      List<String> myCart = (List<String>) session.getAttribute("MyCart");

      if (myCart == null || myCart.isEmpty()) {
          req.setAttribute("MSG", "Your cart is empty!");
      } else {
          req.setAttribute("MSG", "Here are your cart items:");
      }
	 RequestDispatcher rd = req.getRequestDispatcher(page);
	 rd.forward(req, res);
 }
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
