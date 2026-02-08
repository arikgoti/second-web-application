package com.royal.controller;

import java.io.IOException;

import com.royal.bean.StudentBean;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class FourthServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		// REQUEST SCOPE
//		StudentBean s1 = (StudentBean)request.getAttribute("student1");
//		StudentBean s2 = (StudentBean)request.getAttribute("student2");
//		StudentBean s3 = (StudentBean)request.getAttribute("student3");
		
		// SESSION SCOPE
//		HttpSession session = request.getSession();
//		StudentBean s1 = (StudentBean)session.getAttribute("student1");
//		StudentBean s2 = (StudentBean)session.getAttribute("student2");
//		StudentBean s3 = (StudentBean)session.getAttribute("student3");
		
		// CONTEXT SCOPE
		ServletContext context = request.getServletContext();
		StudentBean s1 = (StudentBean)context.getAttribute("student1");
		StudentBean s2 = (StudentBean)context.getAttribute("student2");
		StudentBean s3 = (StudentBean)context.getAttribute("student3");
		
		System.out.println(s1.getId() + " " + s1.getName() + " "  + s1.getStd() + " " + s1.getMarks() + " ");
		System.out.println(s2.getId() + " " + s2.getName() + " "  + s2.getStd() + " " + s2.getMarks() + " ");
		System.out.println(s3.getId() + " " + s3.getName() + " "  + s3.getStd() + " " + s3.getMarks() + " ");
	}
}
