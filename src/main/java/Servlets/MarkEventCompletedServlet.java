package Servlets;

import java.io.IOException;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.GroupSchedulerDAO;
import dao.GroupSchedulerDAOImpl;

@WebServlet("/MarkEventCompletedServlet")
public class MarkEventCompletedServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext context = getServletContext();
		HttpSession session = request.getSession();
		
		String sEventId = request.getParameter("eventId");
		int regid = ((Integer) session.getAttribute("regid")).intValue();
		
		if (sEventId != null) {
			int eventId = Integer.parseInt(sEventId);
			GroupSchedulerDAO dao = GroupSchedulerDAOImpl.getInstance();
			
			boolean flag = dao.markEventCompleted(eventId, regid);
			
			if (flag) {
				// Redirect to the dashboard to see the updated list
				context.getRequestDispatcher("/ViewEvents.jsp").forward(request, response);
			} else {
				response.getWriter().println("Failed to update event status.");
			}
		} else {
			response.getWriter().println("Missing Event ID.");
		}
	}
}