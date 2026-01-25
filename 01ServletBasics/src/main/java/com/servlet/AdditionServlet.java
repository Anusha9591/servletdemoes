package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class AdditionServlet extends GenericServlet {

	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String n1=request.getParameter("number1");
		String n2=request.getParameter("number2");
		int num1=Integer.parseInt(n1);
		int num2=Integer.parseInt(n2);
		int res=num1+num2;
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		out.println("<p>Result=" + (res) + " </p>");
	
	}
	
}
