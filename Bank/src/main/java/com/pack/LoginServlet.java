package com.pack;


import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String pass=req.getParameter("password");
		
		AccountUser a=new AccountUser();
		
		if(email.equals(a.getEmail()) && pass.equals(a.getPassword())) {
			resp.sendRedirect("www.google.com");
		}
		else {
			PrintWriter p=resp.getWriter();
			p.print("<html><body bgcolor='yellow'><h1>Loggin failed</h1></body></html>");
		}
	}

}

