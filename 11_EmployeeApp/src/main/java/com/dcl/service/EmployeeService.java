package com.dcl.service;

import java.util.List;

import com.dcl.entity.Employee;

public interface EmployeeService {

	public Employee insertEmployee(Employee e);
	
	public Employee updateEmployee(Employee e);
	
	public void deleteEmployee(Integer empId);
	
	public Employee getEmpById(Integer empId);
	
	public List<Employee> getAllEmp();
}
