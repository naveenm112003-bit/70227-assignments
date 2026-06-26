package com.wip.sess;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/F2")
public class F2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public F2() {
        super();
        // TODO Auto-generated constructor stub
    }

	
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        response.setContentType("text/html");

        String pwd = request.getParameter("pwdtext");

        out.println("<html>");
        out.println("<head>");
        out.println("<title>F2</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2>" + pwd + "</h2>");

        out.println("</body>");
        out.println("</html>");
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}