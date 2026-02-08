package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.royal.bean.StudentBean;
import com.royal.bean.StudentBean2;
import com.royal.dao.StudentDao;
import com.royal.util.StudentUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class studentRegistration extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		// MIME
		response.setContentType("text/html");
		
		StudentBean2 sbean = new StudentBean2();
		boolean flag = false;
		
		String fullname = request.getParameter("fullname");
		if(StudentUtils.isValidString(fullname))
		{
			sbean.setFullname(fullname);
		}
		else
		{
			request.setAttribute("fullnameERR", "<font color='red'>Please enter valid name.</font>");
			flag = true;
		}
		
		String email = request.getParameter("email");
		if(StudentUtils.isValidString(email))
		{
			sbean.setEmail(email);
		}
		else
		{
			request.setAttribute("emailERR", "<font color='red'>Please enter valid email.</font>");
			flag = true;
		}
		
		String age = request.getParameter("age");
		if(StudentUtils.isValidString(age))
		{
			sbean.setAge(Integer.parseInt(age));
		}
		else
		{
			request.setAttribute("ageERR", "<font color='red'>Please enter valid age.</font>");
			flag = true;
		}
		
		String dob = request.getParameter("dob");
		if(StudentUtils.isValidString(dob))
		{
			sbean.setDob(dob);
		}
		else
		{
			request.setAttribute("dobERR", "<font color='red'>Please enter valid DOB.</font>");
			flag = true;
		}
		
		String gender = request.getParameter("gender");
		if(StudentUtils.isValidString(gender))
		{
			sbean.setGender(gender);
		}
		else
		{
			request.setAttribute("genderERR", "<font color='red'>Please enter valid gender.</font>");
			flag = true;
		}
		
		String hobbies[] = request.getParameterValues("hobby");
		if(hobbies != null)
		{
			sbean.setHobbies(hobbies);
		}
		else
		{
			request.setAttribute("hobbiesERR", "<font color='red'>Please enter valid hobbies.</font>");
			flag = true;
		}
		
		String course = request.getParameter("course");
		if(StudentUtils.isValidString(course))
		{
			sbean.setCourse(course);
		}
		else
		{
			request.setAttribute("courseERR", "<font color='red'>Please enter valid course.</font>");
			flag = true;
		}
		
		String address = request.getParameter("address");
		if(StudentUtils.isValidString(address))
		{
			sbean.setAddress(address);
		}
		else
		{
			request.setAttribute("addressERR", "<font color='red'>Please enter valid address.</font>");
			flag = true;
		}
		
		request.setAttribute("sbean", sbean);
		RequestDispatcher rd = null;
		
		if(flag)
		{
			rd = request.getRequestDispatcher("StudentRegistration.jsp");
		}
		else
		{
			StudentDao dao = new StudentDao();
			int rowsAffected = dao.insertStudent(sbean);
			if(rowsAffected > 0)
			{
				rd = request.getRequestDispatcher("liststudentservlet");
			}
			else
			{
				request.setAttribute("DB-Err", "<font color='red'>Database Connection Error.</font>");
				rd = request.getRequestDispatcher("liststudentservlet");
			}
		}
		rd.forward(request, response);
	}
}
