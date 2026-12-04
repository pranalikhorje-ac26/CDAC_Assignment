package com.currencyconverterdemo.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//@WebServlet("/getdata")
public class InputServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

   
    public InputServlet() {
        
    }

	
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) 
					throws ServletException, IOException {
		
		int amount = Integer.parseInt(request.getParameter("txtAmount"));
		String choice = request.getParameter("radCurrency");
		
		String pageUrl = "";
		
		switch(choice) {
		
		case "d":
			pageUrl = "dollar?amt="+amount; //dollar?amt=10000
			break;		
			
		case "p":
			pageUrl = "pound?amt="+amount;
			break;	
		}
		response.sendRedirect(pageUrl);
	}

}
