package com.dcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.dcl.entity.Employee;
import com.dcl.service.EmployeeService;

import jakarta.validation.Valid;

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
	public String save(@Valid @ModelAttribute Employee e,BindingResult result, Model model) {
		
		if(result.hasErrors()) {
			return "register";
		}
		
		e=eservice.insertEmployee(e);
		model.addAttribute("success", "Emp Data with ID - "+e.getEmpId()+" has been added!");
		return "register";
	}
	
	@GetMapping("/demo")
	@ResponseBody
	public String demo(@RequestParam String name,@RequestParam Integer age) {
		return name+" "+age;
	}
	
	@GetMapping("/test/{name}/jfs")
	@ResponseBody
	public String test(@PathVariable String name) {
		return name;
	}
	
	@GetMapping("/getAll")
	public String getAll(Model model) {
		List<Employee> empList=eservice.getAllEmp();
		model.addAttribute("empList",empList);
		return "view";
	}
	
	@GetMapping("/delete/{empId}")
	public String delete(@PathVariable Integer empId,Model model) {
		eservice.deleteEmployee(empId);
		return "redirect: /getAll";
	}
	
	@GetMapping("/get/{empId}")
	public String get(@PathVariable Integer empId, Model model) {
		Employee e=eservice.getEmpById(empId);
		model.addAttribute("employee",e);
		return "update";
	}
	
	@PostMapping("/update")
	public String update(@ModelAttribute Employee e) {
		e=eservice.updateEmployee(e);
		return "redirect: /getAll";
	}
	
}
