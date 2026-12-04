package com.cookiesdemo.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//WebServlet("/action")
public class SetCookyServlet extends HttpServlet {
	

   
    public SetCookyServlet() {
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		
		PrintWriter pw = response.getWriter();
		
		String uname = request.getParameter("txtUname");
		String choice = request.getParameter("radSite");
		
		String site = "";
		
		switch(choice) {
		
		case "f":
			site = "www.facebook.com";
			break;
		
		case "i":
			site = "www.instagram.com";
			break;
			
		case "a":
			site = "www.amazon.com";
			break;
		}
		//creating cookie obj
		
		Cookie cn = new Cookie("namecooky", uname);
		Cookie cs = new Cookie("sitecooky", site);
		
		//setting up time with cookie
		cn.setMaxAge(30);
		cs.setMaxAge(30);
		
		
		response.addCookie(cn);
		response.addCookie(cs);
		
		pw.println("<!DOCTYPE html>");
		pw.println("<html>");
		pw.println("<head>");
		pw.println("<title>Cookie demo</title>");
		pw.println("</head>");
		pw.println("<body>");
		pw.println("<div>");
		pw.println("<h1>Cookies have been saved to your machine</h1>");
		pw.println("<p>click <a href= \"getcooky\">here</a> to view your cookie</p>");
		pw.println("</div>");
		pw.println("</body>");
		pw.println("</html>");
	}

}
