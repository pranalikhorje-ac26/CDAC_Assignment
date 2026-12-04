package com.jdbclogindemo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//@WebServlet("/error")
public class ErrorServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
    public ErrorServlet() {
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		String msg = request.getParameter("msg");
		String message = "";
		String pageUrl = "";
		
		switch(msg) {
		case "loginerror":
			message= "Invalid login credentials";
			pageUrl="login.html";
			break;
			
		case "regerror":
			message = "Registration failed";
			pageUrl="registration.html";
			break;
		}
		pw.println("<p style=\"color:red; text-align:center\">"+message+"</p>");
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(pageUrl);
		dispatcher.include(request,response);
	}

}
