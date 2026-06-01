package com.nit.main.CLRunner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.main.controller.EmployeeController;
import com.nit.main.model.Employee;

@Component
public class EmployeeRunner implements CommandLineRunner {

	Scanner sc = new Scanner(System.in);

	@Autowired
	private EmployeeController control;

	@Override
	public void run(String... args) throws Exception {
		int ch = 0;

		do {
			System.out.println("\n\n=========== Operations to  be perform ================");
			System.out.println("Enter 1 for the Insert Record into Employee: ");
			System.out.println("Enter 2 for the View all Employee: ");
			System.out.println("Enter 3 for the Serach Employee Based on Id: ");
			System.out.println("Enter 4 for Update Employee Salary : ");
			System.out.println("Enter 5 for Delte Employee Based on Id: ");
			System.out.println("Enter 6 for get Total Payroll : ");
			System.out.println("Enter 7 for the exit");
			System.out.print("Enter the Choice : ");
			ch = Integer.parseInt(sc.nextLine());
			switch (ch) {
			case 1: {
				System.out.println("====Insert Operation====");
				System.out.println("Enter the employee id  ");
				int eid = Integer.parseInt(sc.nextLine());
				System.out.println("Enter the employee Name  ");
				String ename = sc.nextLine();
				System.out.println("Enter the employee Department  ");
				String dept = sc.nextLine();
				System.out.println("Enter the employee Salary  ");
				double salary = Double.parseDouble(sc.nextLine());

				Employee emp = new Employee(eid, ename, dept, salary);
				control.addEmpyee(emp);
			}
				break;
			case 2: {
				System.out.println("==== Total Employee List========");
				control.viewAllEmployee();
			}
				break;
			case 3: {
				System.out.println("=========search Employee Based on Id========");
				int id = Integer.parseInt(sc.nextLine());
				control.searchEmplyeeOnId(id);
			}
				break;
			case 4: {
				System.out.println("=========Update the Employee========");
				System.out.println("Enter the Salary of Employee: ");
				double sal = Double.parseDouble(sc.nextLine());
				System.out.println("Enter the Employee id ");
				int eid = Integer.parseInt(sc.nextLine());
				control.updateEmployeeSalary(sal, eid);
			}
				break;
			case 5: {
				System.out.println("=============Delete Employee On Id=============");
				System.out.println("Enter the Employee id ");
				int eid = Integer.parseInt(sc.nextLine());
				control.deletEmployee(eid);
			}
				break;
			case 6: {
				System.out.println("===========Total Payroll ============");
				control.getEmpTotalPayroll();
			}
				break;
			case 7: {
				System.out.println("Thank For useing this application ");
				System.exit(0);
			}
				break;
			default: {
				System.out.println("invalid Choice..");
			}
			}

		} while (ch != 7);

	}

}
