<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>

<head>
	<title>Register</title>
	<style>
		body {
			font-family: Arial;
			background: #f4f4f4
		}

		.container {
			width: 400px;
			margin: 50px auto;
			background: white;
			padding: 20px;
			border-radius: 5px
		}

		input,
		select {
			width: 100%;
			padding: 10px;
			margin: 8px 0
		}

		button {
			width: 100%;
			padding: 10px;
			background: green;
			color: white;
			border: none
		}
	</style>
</head>

<body>
	<div class="container">
		<h2>User Registration</h2>

		<form action="/HireADriver/register" method="post">

			<label>Full Name</label>
			<input type="text" name="name" required>

			<label>Email</label>
			<input type="email" name="email" required>

			<label>Phone</label>
			<input type="text" name="phone" required>

			<label>Password</label>
			<input type="password" name="password" required>

			<label>Role</label>
			<select name="role">
				<option value="CUSTOMER">Customer</option>
				<option value="DRIVER">Driver</option>
			</select>

			<button type="submit">Register</button>
		</form>
		<%
			String regAck = request.getParameter("regStatus");
			if(null != regAck && regAck.equals("SUCCESS")){
		%>
				<h4> Registration Success. Please try Login with the phone number and password</h4>
				<a href="/HireADrive/login.jsp" />
		<%
			}else if(null == regAck){
		%>
				Registerd User? Try Login<a href="/HireADrive/login.jsp" />
				
		<%
			}else{
		%>
				<h4> Some thing went wrong Try again</h4>
		<%
			}
		%>
	</div>
</body>
</html>