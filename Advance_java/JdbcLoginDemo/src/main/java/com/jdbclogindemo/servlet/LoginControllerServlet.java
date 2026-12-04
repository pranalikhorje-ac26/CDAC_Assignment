package com.jdbclogindemo.servlet;

import java.io.IOException;

import com.jdbclogindemo.daoimpl.UserDaoImpl;
import com.jdbclogindemo.pojo.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


//@WebServlet("/checkuser")
public class LoginControllerServlet extends HttpServlet {
	

    
    public LoginControllerServlet() {
      
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String uname = request.getParameter("txtUname");
		String password = request.getParameter("txtPass");
		
		User user = new User();
		user.setUsername(uname);
		user.setPassword(password);
		
		UserDaoImpl daoImpl = new UserDaoImpl();
		
		if(daoImpl.checkUserCredentials(user)) {
			response.sendRedirect("home?msg=loginsuccess");
		}
		else {
			response.sendRedirect("error?msg=loginerror");
		}
	}

}
