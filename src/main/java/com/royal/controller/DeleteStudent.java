package com.royal.controller;

import java.io.IOException;

import com.royal.dao.StudentDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteStudent extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int id = Integer.parseInt(request.getParameter("id"));
		
		StudentDao dao = new StudentDao();
		int rowsAffected = dao.deleteStudent(id);
		
		RequestDispatcher rd = null;
		if(rowsAffected > 0)
			request.setAttribute("deleteSuccess", "<font color='green'>Student Record deleted</font>");
		else
			request.setAttribute("deleteError", "<font color='red'>Student Record not deleted</font>");
		
		rd = request.getRequestDispatcher("liststudentservlet");
		rd.forward(request, response);
	}
}
