package com.wip.sess;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class CookieEg extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public CookieEg() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		
		Cookie cookie = new Cookie("mycookie","Sanjay");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Serv1</title>");
		out.println("</head>");
		out.println("<body>");
		Cookie[] cks =request.getCookies();
		if(cks != null) {
			out.println("<h3>Cookies Found");
			
			for(int i=0;i<cks.length;i++) {
				cookie = cks[i];
				out.println("Name :" + cookie.getName()+ " -- " + " Value : " + cookie.getValue());
				
			}
		}
	
		
		out.println("</body>");
		out.println("</html>");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
