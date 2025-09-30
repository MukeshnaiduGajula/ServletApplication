package com.vedait.servlet.programs;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet{
	
	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException {
		
		RequestDispatcher rd = req.getRequestDispatcher("/ValidateServletEx");
		rd.forward(req,  res);
	}
	
	@Override
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
		
		String email = req.getParameter("username");
		String password = req.getParameter("password");
		
		PrintWriter pw = res.getWriter();
		pw.println("Response From doPost Method");
		if(email != null && ! email.isBlank()) {
			pw.println("Login Successful, Welcome to Application");
			
		}
		else {
			pw.println("Login Failed, Try Again");
			
		}
		
		HttpSession session = req.getSession();
		session.setAttribute("username", email);
		session.setAttribute("password", password);

		
	}

}
