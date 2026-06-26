<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home page</title>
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
	Welcome to Employee Management System :)

	<div class="container-fluid">
		<div class=" col align-self-center"></div>
		<form action="addEmp" method="post">
			<div class="mb-3">
				<label for="ename" class="form-label">EMP Name</label> <input
					type="text" class="form-control" name="txtename" id="ename"
					placeholder="Enter Emp Name">

			</div>
			<div class="mb-3">
				<label for="email" class="form-label">Email address</label> <input
					type="email" class="form-control" name="txtemail" id="email"
					aria-describedby="emailHelp" placeholder="Enter Emp Email">

			</div>
			<div class="mb-3">
				<label for="pass" class="form-label">Password</label> <input
					type="password" class="form-control" id="pass" name="txtpass"
					placeholder="Enter Emp password">
			</div>

			<button type="submit" class="btn btn-primary">Register
				Employee</button>
		</form>
	</div>
</body>
</html>