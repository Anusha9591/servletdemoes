package com.productwebapp.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/addproduct")
public class AddProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 private Connection con;
 private PreparedStatement preparedstat;
    public AddProductServlet() {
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
    			preparedstat=con.prepareStatement("insert into product values(?,?,?,?);");
    	}catch(ClassNotFoundException | SQLException e1) {
    		e1.printStackTrace();
    	}
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id=request.getParameter("id");
		String name=request.getParameter("name");
		String description=request.getParameter("description");
		String price=request.getParameter("price");
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		if(!isValidInput(id, true)||!isValidInput(name, false)||!isValidInput(description, false)||!isValidInput(price, true)) {
			out.println("<h1>Please enter valid input</h1>");
		}else {
		try{
			preparedstat.setInt(1,Integer.parseInt(id));
			preparedstat.setString(2, name);
			preparedstat.setString(3, description);
			preparedstat.setInt(4,Integer.parseInt(price));
			int result=preparedstat.executeUpdate();
			out.println("Product created Result=" + result);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}	
	}
	private boolean isValidInput(String inputValue, boolean isNumber) {
		if(inputValue==null || inputValue.isBlank() || inputValue.isEmpty()) {
			return false;
		}else if(isNumber) {
			try {
				Integer.parseInt(inputValue);
				return true;
			}catch(NumberFormatException nfe) {
				return false;
			}
		}else {
			return true;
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
