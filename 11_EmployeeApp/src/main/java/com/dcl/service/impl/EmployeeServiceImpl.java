package com.dcl.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.entity.Employee;
import com.dcl.repo.EmployeeRepository;
import com.dcl.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeRepository erepo;
	
	@Autowired
	private EmailService eservice;
	
	@Override
	public Employee insertEmployee(Employee e) {
		e=erepo.save(e);
		eservice.createAccountMail(e);
		return e;
	}

	
	
	@Override
	public Employee updateEmployee(Employee e) {
		return erepo.save(e);
		
	}

	@Override
	public void deleteEmployee(Integer empId) {
		erepo.deleteById(empId);
		
	}

	@Override
	public Employee getEmpById(Integer empId) {
		return erepo.findById(empId).orElse(null);
	}

	@Override
	public List<Employee> getAllEmp() {
		return erepo.findAll();
	}

}
