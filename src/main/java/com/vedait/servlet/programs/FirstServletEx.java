package com.vedait.servlet.programs;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class FirstServletEx implements Servlet {

	@Override
	public void destroy() {
		System.out.println("Destroy Method Executed");
		
	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void init(ServletConfig config) throws ServletException {
		System.out.println("init method executed");
		
	}

	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		
		System.out.println("Request handling started");		
		
		//PrintWriter p = new PrintWriter("");
		
		PrintWriter pw = response.getWriter();
		pw.println("Welcome to web applicatiom");
		
		//int id = 10;
		
		System.out.println("Request handling Completed");

		
	}

}
