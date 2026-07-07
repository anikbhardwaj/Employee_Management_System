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
@WebServlet("/Register")
public class Student  extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		EmployeeDAO edao = new EmployeeDAOImpl();
		EmployeeClass e = new EmployeeClass();
		e.setName(req.getParameter("name"));
		e.setJob(req.getParameter("job"));
		e.setSal(Double.parseDouble(req.getParameter("sal")));
		e.setDno(Integer.parseInt(req.getParameter("dno")));
		e.setMail(req.getParameter("mail"));
		e.setPassword("123456");
		
		edao.addEmployee(e);
		req.setAttribute("Success", "Employee Account Created");
		RequestDispatcher rd = req.getRequestDispatcher("Register.jsp");
		rd.forward(req, resp);
	}
	

}
