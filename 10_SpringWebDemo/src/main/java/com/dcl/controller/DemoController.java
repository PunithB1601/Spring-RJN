package com.dcl.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DemoController {

	@GetMapping("/demo")
	public String demo(Model model) {
		model.addAttribute("message","Welcome to the world of JIRa");
		return "index";
	}
}
