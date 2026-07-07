package MonClass;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import MonClass.EmployeeDAO;
import MonClass.EmployeeClass;
import MonClass.Connector;

public class EmployeeDAOImpl  implements EmployeeDAO {
	String query = "insert into employee values(0,?,?,?,?,?,?)";
	private Connection con;
	
public EmployeeDAOImpl() {
	this.con=Connector.requestConnection();
}
	@Override
	public void addEmployee(EmployeeClass e) {
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, e.getName());
			ps.setString(2, e.getJob());
			ps.setDouble(3, e.getSal());
			
			ps.setString(4, e.getMail());
			ps.setString(5, e.getPassword());
			ps.setInt(6, e.getDno());
			ps.executeUpdate();
			
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	@Override
	public EmployeeClass findById(Integer id) {
		String query = "select * from employee where id=?";
		EmployeeClass e = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				e = new EmployeeClass();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("Name"));
				e.setJob(rs.getString("Sal"));
				e.setSal(rs.getDouble("Sal"));
				e.setDno(rs.getInt("Dno"));
				e.setMail(rs.getString("Mail"));
				e.setPassword(rs.getString("Password"));
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			
		}
		return e;
	}

	@Override
	public List<EmployeeClass> findAll() {
		List<EmployeeClass> elist = new ArrayList<>();
		String query = "select * from employee";
		EmployeeClass e = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				e = new EmployeeClass();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("Name"));
				e.setJob(rs.getString("Job"));
				e.setSal(rs.getDouble("Sal"));
				e.setDno(rs.getInt("Dno"));
				e.setMail(rs.getString("Mail"));
				e.setPassword(rs.getString("Password"));
				elist.add(e);
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return elist;
	}

	@Override
	public EmployeeClass findByMailAndPassword(String mail, String password) {
		String query = "select * from employee where mail=? and password = ?";
		EmployeeClass e = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1,mail);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				e = new EmployeeClass();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("Name"));
				e.setJob(rs.getString("Job"));
				e.setSal(rs.getDouble("Sal"));
				e.setDno(rs.getInt("Dno"));
				e.setMail(rs.getString("Mail"));
				e.setPassword(rs.getString("Password"));
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return e;
	}

	@Override
	public void updateEmployee(EmployeeClass e) {
		String query = "update employee set name=?,job=?,sal=?,dno=?,mail=?,password=? where id = ?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, e.getName());
			ps.setString(2, e.getJob());
			ps.setDouble(3, e.getSal());
			ps.setInt(4, e.getDno());
			ps.setString(5, e.getMail());
			ps.setString(6, e.getPassword());
			ps.setInt(7, e.getId());
			ps.executeUpdate();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
	}

	@Override
	public void deleteEmployee(EmployeeClass e) {
		
	}
	@Override
	public EmployeeClass findByMail(String mail) {
		String query = "select * from employee where mail=?";
		EmployeeClass e = null;
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1,mail);
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				e = new EmployeeClass();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("Name"));
				e.setJob(rs.getString("Job"));
				e.setSal(rs.getDouble("Sal"));
				e.setDno(rs.getInt("Dno"));
				e.setMail(rs.getString("Mail"));
				e.setPassword(rs.getString("Password"));
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return e;
	}

}
