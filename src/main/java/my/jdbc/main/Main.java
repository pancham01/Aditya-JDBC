package my.jdbc.main;

import java.sql.SQLException;

import my.jdbc.dao.EmployeeDao;
import my.jdbc.dao.EmployeeDaoImpl;
import my.jdbc.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {
		EmployeeDao edao = new EmployeeDaoImpl();
		
		Employee emp = new Employee(13, "Vishal", "male", 654654);
		
//		edao.saveEmployee(emp);
		
//		edao.updateEmployee(emp);
		
		
//		edao.deleteEmployeeById(13);
		
//		edao.printAllEmployees();
		
		
		System.out.println(edao.getEmpById(10));
		
		
		System.out.println("Main.main()");
	}

}
