package my.jdbc.dao;

import java.sql.SQLException;
import java.util.List;

import my.jdbc.entity.Employee;

public interface EmployeeDao {

	public void saveEmployee(Employee e);

	public void updateEmployee(Employee e);

	public void deleteEmployeeById(int id) throws SQLException;

	public void printAllEmployees();

	public Employee getEmpById(int id);

	public List<Employee> getAllEmployees();
	

}
