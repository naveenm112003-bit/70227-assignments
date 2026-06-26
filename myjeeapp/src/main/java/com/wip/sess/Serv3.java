package com.wip.sess;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class Serv3 extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Serv3() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		
		HttpSession hs = request.getSession();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Serv3</title>");
		out.println("</head>");
		out.println("<body>");
		out.println(hs.isNew());
		out.println(hs.getId());
		out.println(hs.getCreationTime());
		hs.setAttribute("Watch","1000");
		out.println("<a href='Serv4'>Click here for Serv4</a>");
		out.println("</body>");
		out.println("</html>");
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
