package MonClass;

import java.util.List;

import MonClass.EmployeeClass;

public interface EmployeeDAO {
	void addEmployee(EmployeeClass e);// create

	EmployeeClass findById(Integer id);// read

	List<EmployeeClass> findAll();// read
	
	EmployeeClass findByMail(String mail);

	EmployeeClass findByMailAndPassword(String mail, String password);// read

	void updateEmployee(EmployeeClass e);// update

	void deleteEmployee(EmployeeClass e);// delete

}
