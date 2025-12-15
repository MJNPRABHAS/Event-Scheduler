package Servlets;

import java.io.IOException;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import beans.User;
import dao.GroupSchedulerDAO;
import dao.GroupSchedulerDAOImpl;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext ctxt = getServletContext();
		HttpSession session = request.getSession();
		
		String fname = request.getParameter("fname").trim();
		String lname = request.getParameter("lname").trim();
		String email = request.getParameter("email").trim();
		String pass = request.getParameter("pass").trim();
		String smobile = request.getParameter("mobile").trim();
		String address = request.getParameter("address").trim();
		
		long mobile = Long.parseLong(smobile);
		
		// Create a User bean
		User user = new User(0, fname, lname, email, pass, mobile, address);
		
		GroupSchedulerDAO dao = GroupSchedulerDAOImpl.getInstance();
		int regid = dao.register(user);
		
		if(regid > 0) {
			session.setAttribute("regid", regid);
			session.setAttribute("fname", fname);
			ctxt.getRequestDispatcher("/ViewEvents.jsp").forward(request, response);
		} else {
			request.setAttribute("regError", "Registration failed. Email might already be in use.");
			ctxt.getRequestDispatcher("/Register.html").forward(request, response);
		}
	}
}