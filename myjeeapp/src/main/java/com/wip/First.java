package com.wip;

import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class First extends HttpServlet {
	private static final long serialVersionUID = 1L;
    RequestDispatcher rd;
    
    ServletConfig config;
    ServletContext context;
	public void init(ServletConfig config) {
		System.out.println("From init method");
		this.config =config;
	}
  
    public First() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out=response.getWriter();
		out.println("Hello from First Servlet");
		
		context = config.getServletContext();
		
		String un = request.getParameter("username");
		String pwd = request.getParameter("password");
		
		
		String scun = config.getInitParameter("scun");
		String scpwd = config.getInitParameter("scpwd");
		
		String conun = context.getInitParameter("dbun");
		String conpwd = context.getInitParameter("dbpwd");
		
		if(un.equals(scun) && pwd.equals(scpwd)) {
			out.println("Welcome " + un);
			out.println("DB User Name :" + conun + " -- " + "DB pass : " + conpwd);
		}else {
			out.println("Credentials NOT matched...");
			rd = request.getRequestDispatcher("Second");
			rd.include(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
	
	public void destroy() {
		System.out.println("From destroy method");
	}
  

}