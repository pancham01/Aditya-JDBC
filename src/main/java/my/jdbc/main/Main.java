package my.jdbc.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import my.jdbc.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {

		Employee vishal = new Employee(7, "Vishal", "male", 43433);
		
		
//		URL --> jdbc:mysql://localhost:3306/java17
//		USERNAME --> root
//		PASSWORD --> root
		
//			DriverManager.getConnection("URL", "USERNAME", "PASSWORD");
		
//		1.
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/java17", "root", "root");
//		2.
		Statement statement = connection.createStatement();
		
		statement.executeUpdate("insert into employee values(8,'Vinayak','male',70000)");
		
		System.out.println("Main.main()");
	}

}
