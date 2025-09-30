package com.vedait.servlet.programs;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ValidateServletEx extends HttpServlet {
	
	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		
		String email = req.getParameter("username");
		String password = req.getParameter("password");
		
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.println("<b>Validate Servlet Program for login validation</b>");
		
		if(email != null && ! email.isBlank()) {
			pw.println("Login Successful, Welcome to Application");
			res.sendRedirect("http://localhost:8080/StudentApplication/student");
			
		}
		else {
			pw.println("Login Failed, Try Again");
			RequestDispatcher rd = req.getRequestDispatcher("/index.html");
			rd.include(req,res);
		}
	}

}
