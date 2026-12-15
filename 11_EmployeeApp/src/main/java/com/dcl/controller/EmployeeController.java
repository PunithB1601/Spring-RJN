package com.dcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.dcl.entity.Employee;
import com.dcl.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeService eservice;

	@GetMapping("/welcome")
	public String welcome(Model model) {
		model.addAttribute("employee", new Employee());
		return "register";
	}
	
	@PostMapping("/save")
	public String save(@ModelAttribute Employee e, Model model) {
		e=eservice.insertEmployee(e);
		model.addAttribute("success", "Emp Data with ID - "+e.getEmpId()+" has been added!");
		return "register";
	}
	
	
}
