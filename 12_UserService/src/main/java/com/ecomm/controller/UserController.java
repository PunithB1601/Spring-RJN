package com.ecomm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecomm.dto.UserDto;
import com.ecomm.request.UserRegisterRequest;
import com.ecomm.service.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService uservice;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody UserRegisterRequest request){
		UserDto dto=uservice.register(request);
		return ResponseEntity.ok(dto);
	}
	
}
