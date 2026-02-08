package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class servletConfig extends HttpServlet{

	@Override
	public void init() throws ServletException {
	
		System.out.println("--- Servlet Config --> init() ---");
	}
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		// ServletConfig --> for servlet level
		// ServletContext --> for application level
		
		ServletConfig config =  getServletConfig();
		PrintWriter out = response.getWriter();

		Enumeration<String> e = config.getInitParameterNames();
		while(e.hasMoreElements())
		{
			String paramName = e.nextElement();
			String paramValue = config.getInitParameter(paramName);
			
			out.println("<b><i>" + paramName + "</i></b>" + " = " + paramValue);
		}
		
//		String USERNAME = config.getInitParameter("USERNAME");
//		String PASSWORD = config.getInitParameter("PASSWORD");
//		String TYPE = config.getInitParameter("TYPE");
//		String STAT = config.getInitParameter("STAT");
//		
//		out.println("<b><i>USERNAME</i></b> : " + USERNAME);
//		out.println("<b><i>PASSWORD</i></b> : " + PASSWORD);
//		out.println("<b><i>TYPE</i></b> : " + TYPE);
//		out.println("<b><i>STAT</i></b> : " + STAT);
	}
	
	@Override
	public void destroy() {
		
		System.out.println("--- Servlet Config --> destroy() ---");
	}
}
