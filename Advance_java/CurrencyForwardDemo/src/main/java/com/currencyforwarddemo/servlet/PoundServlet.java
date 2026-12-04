package com.currencyforwarddemo.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/pound")
public class PoundServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

   
    public PoundServlet() {
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		int amount = Integer.parseInt(request.getParameter("txtAmount"));
		
		int ans =amount / 80;
		
		pw.println("<h1>"+amount+"rupees in Pound is :"+ans+"</h1>");
	}

}
