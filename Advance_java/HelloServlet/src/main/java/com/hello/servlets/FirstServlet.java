package com.hello.servlets;

import jakarta.servlet.ServletConfig;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public FirstServlet() {
		System.out.println("Inside constructor:" + this.getClass().getSimpleName());
	}
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("Inside init:" + this.getClass().getSimpleName());

	}

	
	public void destroy() {
		// TODO Auto-generated method stub
	}

@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException{
		// TODO Auto-generated method stub
		System.out.println("Inside doget:" + this.getClass().getSimpleName());
		

	}
@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	// TODO Auto-generated method stub
	System.out.println("Inside doPost:" + this.getClass().getSimpleName());
}
@Override
protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException{
	// TODO Auto-generated method stub
	System.out.println("Inside doPut:" + this.getClass().getSimpleName());
}



}
