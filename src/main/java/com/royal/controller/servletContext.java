package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class servletContext extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		ServletContext context = getServletContext();
		String lang1 = context.getInitParameter("lang_1");
		String lang2 = context.getInitParameter("lang_2");
		String lang3 = context.getInitParameter("lang_3");
		String lang4 = context.getInitParameter("lang_4");
		String lang5 = context.getInitParameter("lang_5");
		
		PrintWriter out = response.getWriter();
		
		out.println("ServletContext :: " + context);
		
		out.println("Lang-1 :: " + lang1);
		out.println("Lang-2 :: " + lang2);
		out.println("Lang-3 :: " + lang3);
		out.println("Lang-4 :: " + lang4);
		out.println("Lang-5 :: " + lang5);
	}
}
