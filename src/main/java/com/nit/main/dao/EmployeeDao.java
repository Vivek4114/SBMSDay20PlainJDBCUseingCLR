package com.nit.main.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.nit.main.model.Employee;

import lombok.Data;

@Data
@Component
public class EmployeeDao {

	Scanner sc = new Scanner(System.in);

	@Autowired
	private DataSource source;

	public void addEmployee(Employee emp) {
		String insertQuery = "INSERT INTO EMPLOYEE VALUES(?,?,?,?)";

		try {
			Connection conn = source.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(insertQuery);

			pstmt.setInt(1, emp.getEmpId());
			pstmt.setString(2, emp.getName());
			pstmt.setString(3, emp.getDepartment());
			pstmt.setDouble(4, emp.getSalary());
			int update = pstmt.executeUpdate();
			if (update > 0) {
				System.out.println("Data is add Succesfully In the Database");
			} else {
				System.out.println("Data is not added Successfully");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void viewAllEmp() {
		String viewEmpQuery = "SELECT * FROM EMPLOYEE";

		try {
			Connection conn = source.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(viewEmpQuery);
			ResultSet rs = pstmt.executeQuery();

			ResultSetMetaData rsmd = rs.getMetaData();
			int count = rsmd.getColumnCount();
			String columnName = null;
			for (int i = 1; i <= count; i++) {

				columnName = rsmd.getColumnName(i);
				int maxGap = Math.max(columnName.length(), rsmd.getPrecision(i));
				System.out.printf("%" + maxGap + "s", columnName);

			}
			System.out.println();
			for (int i = 1; i <= count; i++) {
				columnName = rsmd.getColumnName(i);
				int maxGap = Math.max(columnName.length(), rsmd.getPrecision(i));

				for (int j = 1; j <= maxGap; j++) {
					System.out.printf("%s", "-");
				}
				System.out.print(" ");
			}
			System.out.println();
			rs.next();

			do {
				for (int i = 1; i <= count; i++) {
					columnName = rsmd.getColumnName(i);
					int maxGap = Math.max(rsmd.getPrecision(i), columnName.length());
					System.out.printf("%" + maxGap + "s ", rs.getString(i));
				}
				System.out.println(); 

			} while (rs.next());

//			while (rs.next()) {
//				System.out.println(
//						rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getString(3) + "\t" + rs.getDouble(4));
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void searchEmplyeeOnId(int eid) {
		String searchQuery = "SELECT * FROM EMPLOYEE WHERE EMPID = ?";

		try {
			Connection conn = source.getConnection();
			PreparedStatement stmt = conn.prepareStatement(searchQuery);
			stmt.setInt(1, eid);
			boolean execute = stmt.execute();
			if (execute) {
				ResultSet rs = stmt.executeQuery();
				while (rs.next()) {
					System.out.println(
							rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getString(3) + "\t" + rs.getDouble(4));
				}

			} else {
				System.out.println(eid + " the employee id  not found ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateEmployeeTable(int empId, double salary) {
		String updateQuery = "UPDATE  EMPLOYEE  SET SALARY = ? WHERE EMPID = ? ";
		try {
			Connection conn = source.getConnection();
			PreparedStatement stmt = conn.prepareStatement(updateQuery);
			stmt.setDouble(1, salary);
			stmt.setInt(2, empId);

			int update = stmt.executeUpdate();
			if (update > 0) {
				ResultSet rs = stmt.executeQuery();
				while (rs.next()) {
					System.out.println(
							rs.getInt(1) + "\t" + rs.getString(2) + "\t" + rs.getString(3) + "\t" + rs.getDouble(4));
				}

			} else {
				System.out.println("Data is not Updated..");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void deleteEmployee(int eid) {
		String deleteQuery = "DELETE FROM EMPLOYEE WHERE EMPID = ?";

		try {
			Connection conn = source.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(deleteQuery);
			pstmt.setInt(1, eid);
			int update = pstmt.executeUpdate();
			if (update > 0) {
				System.out.println("Data is deleted Successfully");
			} else {
				System.out.println("Data is not deleted Successfully");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void getTotalPayroll() {
		String payrollQuery = "SELECT SUM(SALARY) FROM EMPLOYEE";
		double totalPayroll = 0;
		try {
			Connection conn = source.getConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(payrollQuery);

			while (rs.next()) {
				System.out.println("Total PayrollSalary " + rs.getDouble(1));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
