package com.userwebapp.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/AddUserServlet")
public class AddUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 private Connection con;
    public AddUserServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
   
    
    public void init(ServletConfig config) {
    	try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		ServletContext context=config.getServletContext();
    		String dburl=context.getInitParameter("dburl");
    		String dbuser=context.getInitParameter("dbuser");
    		String dbpassword=context.getInitParameter("dbpassword");
    		 con=DriverManager.getConnection(dburl,dbuser,dbpassword);
    	}catch(ClassNotFoundException | SQLException e1) {
    		e1.printStackTrace();
    	}
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String firstName=request.getParameter("firstName");
		String lastName=request.getParameter("lastName");
		String emailId=request.getParameter("emailId");
		String password=request.getParameter("password");
		
		try(
		Statement stat=con.createStatement(); ){
			int result=stat.executeUpdate("insert into user values('"+firstName+"', '"+lastName+"','"+emailId+"','"+password+"')");
			PrintWriter out=response.getWriter();
			if(result>0) {
				out.println("<h1>User created in DB</h1>");
			}else {
				out.println("<h1>Error creating user</h1>");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	 @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
		 response.sendRedirect("adduser.html");
	    }
public void destroy() {
	try {
		if(con!=null) {
			con.close();
		}
	}catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
