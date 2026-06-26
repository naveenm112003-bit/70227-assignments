package com.wip;

import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Second extends HttpServlet {
	private static final long serialVersionUID = 1L;

	ServletConfig config;
	ServletContext context;
	public void init(ServletConfig config) {
		System.out.println("From init method");
		this.config = config;
	}

	public Second() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		out.println("Hello from Second Servlet");
		context = config.getServletContext();

		//String un = request.getParameter("username");
		String scun = config.getInitParameter("secun");
		String conun = context.getInitParameter("dbun");
		String conpwd = context.getInitParameter("dbpwd");

		out.println("Hey User !!!" + scun);
		out.println("2 DB User Name :" + conun + " -- " + " 2 DB pass : " + conpwd);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

	public void destroy() {
		System.out.println("From destroy method");
	}
  
}