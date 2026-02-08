package com.royal.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// By init() method, servlet object is created for 1 time only.
// After creating servlet object, for every call, service() mathod will get called of same servlet.
// On stopping server, destroy() method will get called for each different servlet.

public class ServletLife extends HttpServlet{

	@Override
	public void init() throws ServletException {
		
		System.out.println("--- Servlet_Life ---> init() ---");
	}
	
	@Override
	protected void service(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
	
		System.out.println("--- Servlet_Life ---> service() ---");
	}
	
	@Override
	public void destroy() {
	
		System.out.println("--- Servlet_Life ---> destroy() ---");
	}
}
