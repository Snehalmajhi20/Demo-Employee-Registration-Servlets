package com.employeeregistration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Employee extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String phone = req.getParameter("phone");
		String gender = req.getParameter("gender");
		String job = req.getParameter("job");
//		System.out.println(name+ " "+ email+" "+password+" "+phone+" "+ gender+" "+job);
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		out.println("<h1>Name: "+name + "</h1>");
		out.println("<h1>Email: "+email + "</h1>");
		out.println("<h1>Password: "+password + "</h1>");
		out.println("<h1>Phone: "+phone + "</h1>");
		out.println("<h1>Gender: "+gender + "</h1>");
		out.println("<h1>Job: "+job + "</h1>");
		
		
		Connection connection = null;
		PreparedStatement ps = null;
		
		String url = "jdbc:mysql://localhost:3306/Servlets";
		String username = "root";
		String password1 = "1220";
		String queryString = "INSERT INTO employee (name, email, password, phone, gender, job)VALUES(?,?,?,?,?,?)";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			connection = DriverManager.getConnection(url, username, password1);
			
			ps = connection.prepareStatement(queryString);
			
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, password);
			ps.setString(4, phone);
			ps.setString(5, gender);
			ps.setString(6, job);
			
			int status = ps.executeUpdate();
				if(status>0) {
					System.out.println("Data Inserted Successfully....");
				}
				else {
					System.out.println("Data Insertion failed! , try again.");
				}
		}
		catch (ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
		catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
	

}
