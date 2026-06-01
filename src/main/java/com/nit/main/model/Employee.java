package com.nit.main.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Employee {
	
	int empId;
	String name;
	String department;
	double salary;

}
