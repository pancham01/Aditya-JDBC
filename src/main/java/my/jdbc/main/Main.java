package my.jdbc.main;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

import my.jdbc.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {
		
		Scanner sc = new Scanner(System.in);
//		Employee vishal = new Employee();
//		
//		vishal.setName(sc.nextLine());
		
		
		
		
		Employee vikas = new Employee(11, "Vikas", "male", 43433);
		
		
		DriverManager.getConnection("jdbc:mysql://localhost:3306/java17", "root", "root").createStatement().executeUpdate("insert into employee values("+vikas.getId()+",'"+vikas.getName()+"','"+vikas.getGender()+"',"+vikas.getSalary()+")");
		
		System.out.println("Main.main()");
	}

}
