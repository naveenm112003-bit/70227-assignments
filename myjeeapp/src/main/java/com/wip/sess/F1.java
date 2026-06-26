package com.wip.sess;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/F1")
public class F1 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public F1() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		String un = request.getParameter("username");
		String pwd = request.getParameter("password");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>SS1</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<form action='F2' method='get'>");
		out.println("<input type='text' name='pwdtext' value='" + un + "' hidden/>");
		out.println("<input type='submit'  value='Passon'/>");
		out.println("</form>");
		out.println("</body>");
		out.println("</html>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}