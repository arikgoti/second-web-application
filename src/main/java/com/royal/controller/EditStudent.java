package com.royal.controller;

import java.io.IOException;

import com.royal.bean.StudentBean2;
import com.royal.dao.StudentDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EditStudent extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int id = Integer.parseInt(request.getParameter("id"));
		StudentDao dao = new StudentDao();
		StudentBean2 sbean = dao.getStudent(id);
		request.setAttribute("sbean", sbean);
		
		RequestDispatcher rd = null;
		if(sbean == null)
		{
			request.setAttribute("dbErr","<font color='red'>Database Connection Error.</font>");
			rd = request.getRequestDispatcher("liststudentservlet");
		}
		else
		{
			rd = request.getRequestDispatcher("EditStudent.jsp");
		}
		rd.forward(request, response);
	}
}
