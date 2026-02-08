package com.royal.controller;

import java.io.IOException;

import com.royal.bean.StudentBean;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ThirdServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		StudentBean s1 = new StudentBean(18, "Virat", 12, 84);
		StudentBean s2 = new StudentBean(45, "Rohit", 11, 56);
		StudentBean s3 = new StudentBean(8, "Jadeja", 10, 32);
		
		
		// REQUEST SCOPE
//		request.setAttribute("student1", s1);
//		request.setAttribute("student2", s2);
//		request.setAttribute("student3", s3);
		
		// SESSION SCOPE
//		HttpSession session = request.getSession();
//		session.setAttribute("student1", s1);
//		session.setAttribute("student2", s2);
//		session.setAttribute("student3", s3);
		
		// CONTEXT SCOPE
		ServletContext context = request.getServletContext();
		context.setAttribute("student1", s1);
		context.setAttribute("student2", s2);
		context.setAttribute("student3", s3);
		
//		request.getRequestDispatcher("fourthservlet").forward(request, response);
	}
}
