package com.userwebapp.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/ListUserServlet")  // this annotation is not used when we are specifically using webxml for instatiating our servlet wen using init parameter but need it for context param
public class ListUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
  
    public ListUserServlet() {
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
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		
		try(Statement stat=con.createStatement(); ){
			ResultSet rs=stat.executeQuery("select * from user");
			PrintWriter out=response.getWriter();
			response.setContentType("text/html");
			out.println("<table border=1>");
			out.println("<tr>");
			out.println("<th>First Name</th>");
			out.println("<th>Last Name</th>");
			out.println("<th>Email</th>");
			out.println("</tr>");
			while(rs.next()) {
				String firstName=rs.getString(1);
				String lastName=rs.getString(2);
				String email=rs.getString(3);
				out.println("<tr>");
				out.println("<td>"+firstName+"</td>");
				out.println("<td>"+lastName+"</td>");
				out.println("<td>"+email+"</td>");
				out.println("<tr>");
			}
			out.println("<table>");
			out.println("<a href=\"index.html\">Home</a>");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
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
