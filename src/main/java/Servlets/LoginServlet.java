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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext ctxt = getServletContext();
		HttpSession session = request.getSession();
		
		String email = request.getParameter("email").trim();
		String pass = request.getParameter("pass").trim();
		
		if(email.isEmpty() || pass.isEmpty()) {
			request.setAttribute("loginError", "Email/Password cannot be empty.");
			ctxt.getRequestDispatcher("/Login.jsp").forward(request,response);
		} else {
			GroupSchedulerDAO dao = GroupSchedulerDAOImpl.getInstance();
			int regid = dao.login(email, pass); 
			
			if(regid > 0) {
				session.setAttribute("regid", regid); 
				ctxt.getRequestDispatcher("/ViewEvents.jsp").forward(request, response);
			} else {
				request.setAttribute("loginError", "Invalid Email or Password.");
				ctxt.getRequestDispatcher("/Login.jsp").forward(request, response);
			}
		}
	}
}