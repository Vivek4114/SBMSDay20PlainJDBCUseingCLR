package com.nit.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nit.main.model.Employee;
import com.nit.main.service.EmployeeService;

import lombok.Data;

@Controller
@Data
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	

	public void addEmpyee(Employee emp) {
		service.addEmp(emp);
	}
	
	public void viewAllEmployee() {
		service.viewAllEmp();
	}
	
	public void searchEmplyeeOnId(int eid) {
		service.searchEmplyee(eid); 
	}
	
	public void updateEmployeeSalary(double salary, int eid) {
		 service.updateEmp(salary, eid);
	}
	
	public void deletEmployee(int eid) {
		 service.deletEmp(eid);
	}
	
	public void getEmpTotalPayroll() {
		service.getPayroll();
	}
	

}
