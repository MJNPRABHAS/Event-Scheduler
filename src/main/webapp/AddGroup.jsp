<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Create Group</title>
</head>
<body>
	<%
	    // Session check
	    if (session.getAttribute("regid") == null) {
	        response.sendRedirect("Login.jsp");
	        return; 
	    }
	%>
	
	<h3 align="center">Create New Group</h3>
	<form method="post" action="./AddGroupServlet">
		<table border="1" align="center">
			<tr>
				<th>Group Name</th>
				<td><input type="text" name="groupName" required></td>
			</tr>
			<tr>
				<th><input type="submit" value="Create Group"></th>
				<td><input type="reset" value="Clear"></td>
			</tr>
		</table>
	</form>
	<p align="center"><a href="ViewEvents.jsp">Back to Dashboard</a></p>
	
	<%-- Displaying Error if present --%>
	<% 
		String error = (String) request.getAttribute("error");
		if (error != null) {
			out.println("<p style='color:red;' align='center'>" + error + "</p>");
		}
	%>
</body>
</html>