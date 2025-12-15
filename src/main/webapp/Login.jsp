<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>User Login</title>
</head>
<body>
	<h3 align="center">User Login</h3>
	<form method="post" action="./LoginServlet">
		<table border="1" align="center">
			<tr><th>Email</th><td><input type="email" name="email" required></td></tr>
			<tr><th>Password</th><td><input type="password" name="pass" required></td></tr>
			<tr>
				<th><input type="submit" value="Login"></th>
				<td><input type="reset" value="Clear"></td>
			</tr>
		</table>
	</form>
	<p align="center">New user? <a href="Register.html">Register Here</a></p>
	
	<%-- Displaying Login Error if present --%>
	<% 
		String error = (String) request.getAttribute("loginError");
		if (error != null) {
			out.println("<p style='color:red;' align='center'>" + error + "</p>");
		}
	%>
</body>
</html>