package stdApp;

import java.io.IOException;

import MonClass.EmployeeClass;
import MonClass.EmployeeDAO;
import MonClass.EmployeeDAOImpl;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/forgotPassword")
public class forgot extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		EmployeeDAO edao = new EmployeeDAOImpl();
		EmployeeClass e = edao.findByMail(req.getParameter("mail"));
		if (e != null) {
			
			if (req.getParameter("password").equals(req.getParameter("confirm"))) {
				e.setPassword(req.getParameter("password"));
				
				edao.updateEmployee(e);
				req.setAttribute("sucess", "password updated");
				RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
				rd.forward(req, resp);
			} else {
				req.setAttribute("error", "password mismatch");
				RequestDispatcher rd = req.getRequestDispatcher("forget.jsp");
				rd.forward(req, resp);
			}
		} else {
			req.setAttribute("error1", "user not found");
			RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
		}
	}
}
