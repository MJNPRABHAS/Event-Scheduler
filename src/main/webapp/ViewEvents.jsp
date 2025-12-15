<%@page import="beans.Event"%>
<%@page import="beans.Group"%>
<%@page import="dao.GroupSchedulerDAOImpl"%>
<%@page import="dao.GroupSchedulerDAO"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Group Scheduler Dashboard</title>
<style>
    .completed {
        text-decoration: line-through;
        background-color: #f0f0f0;
        color: #888;
    }
</style>
</head>
<body>
	<%
		// Check for session
	    Object obj = session.getAttribute("regid");
	    if (obj == null) {
	        response.sendRedirect("Login.jsp");
	        return; 
	    }
	    Integer in = (Integer) obj;
	    int regid = in.intValue();
	    
	    GroupSchedulerDAO dao = GroupSchedulerDAOImpl.getInstance();
	    String flname = dao.getFLNameByRegId(regid);
	    
	    // Fetch User's Groups and Events
	    List<Group> userGroups = dao.findAllGroupsByRegId(regid);
	    List<Event> events = dao.findAllEventsByRegId(regid);
	%>
	
	<p align="right">
	    Welcome **<%=flname%>**, 
        <a href="AddGroup.jsp">Create Group</a> | 
	    <a href="./LogoutServlet">Logout</a> 
	</p>
	
	<h3 align="center">Add New Event/Task</h3>
	
	<form method="post" action="./AddEventServlet">
		<table border="1" align="center" width="30%">
			<tr>
				<th>Group</th>
				<td>
					<select name="groupId" required>
						<option value="">-- Select Group --</option>
						<% for(Group group : userGroups) { %>
							<option value="<%=group.getGroupId()%>"><%=group.getGroupName()%></option>
						<% } %>
					</select>
					<% if(userGroups.isEmpty()) { %>
						(No groups yet. <a href="AddGroup.jsp">Create one</a>)
					<% } %>
				</td>
			</tr>
			<tr>
				<th>Event Title</th>
				<td><input type="text" name="title" required></td>
			</tr>
			<tr>
				<th>Date</th>
				<td><input type="date" name="eventDate" required></td>
			</tr>
			<tr>
				<th>Time</th>
				<td><input type="time" name="eventTime"></td>
			</tr>
			<tr>
				<th>Description</th>
				<td><textarea name="description" rows="3"></textarea></td>
			</tr>
			<tr>
				<th><input type="submit" value="Add Event"></th>
				<td><input type="reset" value="Clear"></td>
			</tr>
		</table>
	</form>
	
	<hr/>
	
	<h3 align="center">Your Upcoming Events</h3>
	
	<table border="1" width="70%" align="center">
		<tr>
			<th>ID</th>
			<th>Group</th>
			<th>Title</th>
			<th>Date & Time</th>
			<th>Status</th>
			<th>Action</th>
		</tr>
		<%
			for(Event event : events) {
				int eventId = event.getEventId();
				Group group = dao.getGroupById(event.getGroupId());
				String groupName = (group != null) ? group.getGroupName() : "N/A";
				
				String statusText;
				String rowClass = "";
				if (event.getIsCompleted() == 3) {
				    statusText = "Completed";
				    rowClass = "completed";
				} else if (event.getIsCompleted() == 2) {
				    statusText = "In Progress";
				} else {
				    statusText = "Not Started";
				}
		%>
				<tr class="<%=rowClass%>">
					<td><%=eventId%></td>
					<td><%=groupName%></td>
					<td><%=event.getTitle()%></td>
					<td><%=event.getEventDate()%> <%=event.getEventTime() != null ? event.getEventTime() : ""%></td>
					<td><%=statusText%></td>
					<td>
						<% if(event.getIsCompleted() != 3) { %>
							<a href="./MarkEventCompletedServlet?eventId=<%=eventId%>">Complete</a>
						<% } else { %>
							Done
						<% } %>
					</td>
				</tr>
		<%
			}
		%>
	</table>
</body>
</html>