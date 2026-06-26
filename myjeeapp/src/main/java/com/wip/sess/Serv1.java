package com.wip.sess;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class Serv1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public Serv1() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		
		HttpSession hs = request.getSession();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Serv1</title>");
		out.println("</head>");
		out.println("<body>");
		out.println(hs.isNew());
		out.println(hs.getId());
		out.println(hs.getCreationTime());
		
		
		hs.setAttribute("Toy","500");
		out.println("<a href='Serv2'>Click here for Serv2</a>");
		
		out.println("</body>");
		out.println("</html>");
		
		
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
