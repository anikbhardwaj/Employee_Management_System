package stdApp;

import java.io.IOException;



import MonClass.EmployeeClass;
import MonClass.EmployeeDAOImpl;
import MonClass.EmployeeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class login extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EmployeeDAO edao = new EmployeeDAOImpl();

        EmployeeClass emp1= edao.findByMailAndPassword(req.getParameter("mail"), req.getParameter("pass"));
		if(emp1!=null) {
			HttpSession session=req.getSession();
			session.setAttribute("employee", emp1);
			resp.sendRedirect("Dashboard.jsp");
//			req.setAttribute(" employee", e);
//			RequestDispatcher rd=req.getRequestDispatcher("Dashboard.jsp");
//			rd.forward(req, resp);
		}else {
			req.setAttribute("error", "invalid user");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
   }
    }
