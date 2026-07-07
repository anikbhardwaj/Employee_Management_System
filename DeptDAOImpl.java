package MonClass;


import java.sql.Connection;
import java.util.List;

import MonClass.DeptDAO;
import MonClass.Dept;
import MonClass.Connector;

public class DeptDAOImpl implements DeptDAO {
	private Connection con;
	
	public DeptDAOImpl() {
		this.con=Connector.requestConnection();
	}


	public void addDept(Dept t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Dept findById(Dept d) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Dept> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateDept(Dept d) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteDept(Integer dno) {
		// TODO Auto-generated method stub
		
	}

}