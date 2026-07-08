package com.kce.in;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String user=request.getParameter("name");
		String password=request.getParameter("pass");
		if(user.equalsIgnoreCase("administrator@kce.ac.in")&& password.equalsIgnoreCase("password")) {
			
			     RequestDispatcher rd =request.getRequestDispatcher("Admin.jsp");
			     
			     rd.forward(request,response);
			     
		}
		
		else {
			HttpSession ses=request.getSession();
			 
		    String arr[]=user.split("@");
		    //Cookie c= new Cookie("user",arr[0]);
			  //response.addCookie(c);
		    ses.setAttribute("user", arr[0]);
		   ses.setAttribute("pass", password);
		    RequestDispatcher rd =request.getRequestDispatcher("User.jsp");
		    rd.forward(request, response);
			
			
			
			
		    
		    
		    
			

		  
		  
		  
		 
		}
	}

}
