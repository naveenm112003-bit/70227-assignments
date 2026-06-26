<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="false" errorPage="errpage.jsp"%>
    
<%@include file="index.html" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Index</title>
</head>
<body>
	<%
		out.println("I am from JSP file");
	
	%>
	<%= new Date() %>
	
	<%! int x=500; %>
	
	<%-- 
	<%
	out.println(x);
	
	%>    
	--%>
	
	      <%
       
            int x = Integer.parseInt(request.getParameter("x")) ;
 
            %>
            <h2>You pass the number: <%=x%></h2>
        <%--    <%
 
        } catch (NumberFormatException ex) {
            %>
            <h2>Error: x must be a number</h2>
            <%
        } --%>
    %>
</body>
</html>