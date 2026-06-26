<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
	crossorigin="anonymous">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.min.js"
	integrity="sha384-0pUGZvbkm6XF6gxjEnlmuGrJXVbNuzT9qBBavbLwCsOGabYfZo0T0to5eqruptLy"
	crossorigin="anonymous"></script>
	
	
</head>
<body>
	Welcome To Home Page
	<a href="registerpage">Add Employee</a>
	<table class="table table-hover">
		
			<tr>
				<th scope="col">Eid</th>
				<th scope="col">Ename</th>
				<th scope="col">Email</th>
				<th scope="col">Password</th>
			</tr>
		
			<c:forEach var="row" items="${allEmp }">
			<tr>
				<td><c:out value="${ row.eid}" /> </td>
				<td><c:out value="${ row.ename}" /> </td>
				<td><c:out value="${ row.email}" /> </td>
				<td><c:out value="${ row.password}" /></td>
				<td><a href="edit?eid=${row.eid}&ename=${row.ename}&email=${row.email}&password=${row.password}">Edit</a></td>
				<td><a href="delete?eid=${row.eid}">X</a></td>
			</tr>
			</c:forEach>
		
	</table>
</body>
</html>