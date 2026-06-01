package com.nit.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.main.dao.EmployeeDao;
import com.nit.main.model.Employee;

import lombok.Data;

@Service("service")
@Data
public class EmployeeService {
	
	@Autowired
	private EmployeeDao empdao;
	
	public void addEmp(Employee emp) {
		empdao.addEmployee(emp);
	}
	
	public void viewAllEmp() {
		empdao.viewAllEmp();
	}
	
	public void searchEmplyee(int eid) {
		empdao.searchEmplyeeOnId(eid);
	}
	
	public void updateEmp(double salary, int eid) {
		empdao.updateEmployeeTable(eid, salary);
	}
	
	public void deletEmp(int eid) {
		empdao.deleteEmployee(eid);
	}
	
	public void getPayroll() {
		empdao.getTotalPayroll();
	}

}
