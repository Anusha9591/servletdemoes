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

/**
 * Servlet implementation class UpdateUserServlet
 */
@WebServlet("/UpdateUserServlet")
public class UpdateUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public UpdateUserServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    private Connection con;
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
		
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		try(
		Statement stat=con.createStatement(); ){
			int result = stat.executeUpdate(
				    "UPDATE user SET password='" + password + "' WHERE email='" + email + "'");

			PrintWriter out=response.getWriter();
			if(result>0) {
				out.println("<h1>Password updated</h1>");
			}else {
				out.println("<h1>Error updating user password</h1>");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	 @Override
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
		 response.sendRedirect("updateuser.html");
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
