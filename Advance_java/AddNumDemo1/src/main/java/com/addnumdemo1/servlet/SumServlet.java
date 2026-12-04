package com.addnumdemo1.servlet;
import java.io.PrintWriter;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//@WebServlet("/add")
public class SumServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

   
    public SumServlet() {
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		
		int fnum = Integer.parseInt(request.getParameter("firstnum"));
		int snum = Integer.parseInt(request.getParameter("secondnum"));
		
		int ans = fnum + snum;
		
		pw.println("<!DOCTYPE html>");
		pw.println("<html>");
		pw.println("<head>");
		pw.println("<title>Adding two numbers</title>");
		pw.println("</head>");
		pw.println("<body>");
		pw.println("<div>");
		pw.println("<h1>sum of  "+fnum+" and "+snum+" is : "+ans+"</h1>");
		pw.println("</div>");
		pw.println("</body>");
		pw.println("</html>");
		pw.println("<!DOCTYPE html>");
		
	}

}
