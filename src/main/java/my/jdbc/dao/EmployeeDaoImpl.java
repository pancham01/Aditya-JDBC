package my.jdbc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import my.jdbc.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

	public static String INSERT_QEURY = "INSERT INTO EMPLOYEE VALUES(%d,'%s','%s',%d)";

	public static String UPDATE_QEURY = "UPDATE EMPLOYEE SET NAME = '%s' , SALARY = %d WHERE ID = %d";

	public static String DELETE_QEURY = "DELETE FROM EMPLOYEE WHERE ID = %d";

	public static String SELECT_QEURY = "SELECT * FROM EMPLOYEE ";
	
	public static String SELECT_EMP_BY_ID_QEURY = "SELECT * FROM EMPLOYEE WHERE ID = %d";

	static Connection connection = null;

	static {

		try {

			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java17", "root", "root");

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void saveEmployee(Employee e) {

		try (Statement statement = connection.createStatement()) {

			statement.executeUpdate(String.format(INSERT_QEURY, e.getId(), e.getName(), e.getGender(), e.getSalary()));

			System.err.println(String.format(INSERT_QEURY, e.getId(), e.getName(), e.getGender(), e.getSalary()));

		} catch (SQLException e1) {
			e1.printStackTrace();
		}

	}

	@Override
	public void updateEmployee(Employee e) {
		try (Statement statement = connection.createStatement()) {

			statement.executeUpdate(String.format(UPDATE_QEURY, e.getName(), e.getSalary(), e.getId()));

			System.err.println(String.format(UPDATE_QEURY, e.getName(), e.getSalary(), e.getId()));

		} catch (SQLException e1) {
			e1.printStackTrace();
		}
	}

	@Override
	public void deleteEmployeeById(int id) throws SQLException {

		Statement statement = connection.createStatement();

		statement.executeUpdate(String.format(DELETE_QEURY, id));

		System.err.println(String.format(DELETE_QEURY, id));

	}

	@Override
	public void printAllEmployees() {

		try (Statement statement = connection.createStatement()) {

			ResultSet resultSet = statement.executeQuery(SELECT_QEURY);

			while (resultSet.next()) {
				System.out.println("ID = " + resultSet.getInt(1) + "\t Name = " + resultSet.getString(2)
						+ "\t Gender = " + resultSet.getString(3) + "\t Salary = " + resultSet.getInt(4));
			}

			System.err.println(SELECT_QEURY);

		} catch (SQLException e1) {
			e1.printStackTrace();
		}

	}

	@Override
	public Employee getEmpById(int id) {
		Employee e = new Employee();

		try (Statement statement = connection.createStatement()) {

			ResultSet resultSet = statement.executeQuery(String.format(SELECT_EMP_BY_ID_QEURY,id));

			while (resultSet.next()) {

				e.setId(resultSet.getInt(1));
				e.setName(resultSet.getString(2));
				e.setGender(resultSet.getString(3));
				e.setSalary(resultSet.getInt(4));
				
			}

			System.err.println(String.format(SELECT_EMP_BY_ID_QEURY,id));

		} catch (SQLException e1) {
			e1.printStackTrace();
		}

		return e;
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return null;
	}

}
