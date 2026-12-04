package com.currencyforwarddemo.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/getdata")
public class InputServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

   
    public InputServlet() {
        
    }

	
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) 
					throws ServletException, IOException {
		
		String choice = request.getParameter("radCurrency");
		
		String pageUrl = "";
		
		switch(choice) {
		
		case "d":
			pageUrl = "dollar";
			break;		
			
		case "p":
			pageUrl = "pound";
			break;	
		}
		//server side redirection using request dispatcher 
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(pageUrl);
		dispatcher.forward(request, response);
	}

}
