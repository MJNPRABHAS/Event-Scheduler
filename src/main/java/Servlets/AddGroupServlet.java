package Servlets;

import java.io.IOException;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import beans.Group;
import dao.GroupSchedulerDAO;
import dao.GroupSchedulerDAOImpl;

@WebServlet("/AddGroupServlet")
public class AddGroupServlet extends HttpServlet {
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext context = getServletContext();
		HttpSession session = request.getSession();
		
		String groupName = request.getParameter("groupName").trim();
		// Get regid from session
		int regid = ((Integer) session.getAttribute("regid")).intValue(); 
		
		Group group = new Group(0, groupName, regid);
		
		GroupSchedulerDAO dao = GroupSchedulerDAOImpl.getInstance();
		boolean flag = dao.addGroup(group, regid);
		
		if (flag) {
			// Redirect back to the event view to see the new group
			context.getRequestDispatcher("/ViewEvents.jsp").forward(request, response);
		} else {
			request.setAttribute("error", "Failed to add group.");
			context.getRequestDispatcher("/AddGroup.jsp").forward(request, response);
		}
	}
}