package com.kce.in;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession();
		//Cookie c[]=request.getCookies();
		//String uname=c[0].getValue().toString();
		
		
		 String uname=(String)session.getAttribute("username");
		 String upass=(String)session.getAttribute("pass");
		 PrintWriter out=response.getWriter();
		 response.setContentType("text/html");
		  out.write("<html><body>");
		  out.write("<h4> WELCOME USER</h4>");
		  out.write("<h4> USER</h4>"+uname);
		  out.write("<h4> YOUR PASSWORD</h4>"+upass);
		  
	}

}
