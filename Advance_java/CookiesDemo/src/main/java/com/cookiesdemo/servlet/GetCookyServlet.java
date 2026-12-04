package com.cookiesdemo.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/getcooky")
public class GetCookyServlet extends HttpServlet {
	

   
    public GetCookyServlet() {
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, 
			HttpServletResponse response) 
					throws ServletException, IOException {
	
		response.setContentType("text/html");		
		PrintWriter pw = response.getWriter();
		
		String uname="", site="";
		
		Cookie [] arr = request.getCookies();
		
		for(Cookie c: arr) {
			
			if(c.getName().equals("namecooky"))
				uname = c.getValue();
			if(c.getName().equals("sitecooky"))
				site = c.getValue();
		}
		
		
		
		pw.println("<!DOCTYPE html>");
		pw.println("<html>");
		pw.println("<head>");
		pw.println("<title>Cookie get page</title>");
		pw.println("</head>");
		pw.println("<body>");
		pw.println("<div>");
		pw.println("<h1>Your cookies are :</h1>");
		pw.println("<h1>your username is "+uname+"</h1>");
		pw.println("<h1>your favourite site is "+site+"</h1>");
		pw.println("</div>");
		pw.println("</body>");
		pw.println("</html>");
		}
		
	
		
	}


