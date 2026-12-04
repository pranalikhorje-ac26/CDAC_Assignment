package com.jdbclogindemo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
    public HomeServlet() {
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter pw = response.getWriter();
		
		String uname = request.getParameter("txtUname");
		
		pw.println("<!DOCTYPE html>");
		pw.println("<html>");
		pw.println("<head>");
		pw.println("<title>Cookie get page</title>");
		pw.println("</head>");
		pw.println("<body>");
		pw.println("<div>");
		pw.println("<h1>Welcome "+uname+" to your home page</h1>");
		pw.println("<p>Cick <a href=\"logout\">here</a> to logout<p>");
		pw.println("</div>");
		pw.println("</body>");
		pw.println("</html>");
		
//		String msg = request.getParameter("msg");
//		String message = "";
//		String pageUrl = "";
//		
//		switch(msg) {
//		case "regsuccess":
//			message= "Registration successfull";
//			pageUrl="login.html";
//			break;
//			
		
		}
//		pw.println("<p style=\"color:green; text-align:center\">"+message+"</p>");
//		
//		RequestDispatcher dispatcher = request.getRequestDispatcher(pageUrl);
//		dispatcher.include(request,response);
	}


