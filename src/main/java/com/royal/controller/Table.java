package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.*;

public class Table extends HttpServlet{

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Scanner obj = new Scanner(System.in);
		
		int num;
		
		PrintWriter out = response.getWriter();
//		out.println("<h1>Table of 5 :</h1>");
		
		System.out.print("Enter the number : ");
		num = obj.nextInt();
		for(int i = 1 ; i <= 10 ; i++)
		{
			out.println(num + " X " + i + " = " + num * i);
		}
	}
}
