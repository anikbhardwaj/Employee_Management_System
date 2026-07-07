package stdApp;

import java.io.IOException;

import MonClass.EmployeeClass;
import MonClass.EmployeeDAO;
import MonClass.EmployeeDAOImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/resetPassword")
public class reset extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		EmployeeDAO edao = new EmployeeDAOImpl();
		HttpSession session = req.getSession();
		EmployeeClass e = (EmployeeClass)session.getAttribute("employee");
		if(e.getPassword().equals(req.getParameter("currentPassword"))) {
			if(req.getParameter("newPassword").equals(req.getParameter("confirmPassword"))) {
				e.setPassword(req.getParameter("newPassword"));
				edao.updateEmployee(e);
				req.setAttribute("success", "Password Changed Successfully");
				req.getRequestDispatcher("reset.jsp").forward(req, resp);;
			}else {
				req.setAttribute("error", "Mismatched");
				req.getRequestDispatcher("reset.jsp").forward(req,resp);
			}
		}
		else {
			req.setAttribute("error", "Invalid");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
		
	}
	

}
