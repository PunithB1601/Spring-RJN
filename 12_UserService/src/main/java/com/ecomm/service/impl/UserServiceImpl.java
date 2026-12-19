package com.ecomm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecomm.dto.UserDto;
import com.ecomm.entity.User;
import com.ecomm.repository.UserRepository;
import com.ecomm.request.UserRegisterRequest;
import com.ecomm.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository urepo;
	
	@Override
	public UserDto register(UserRegisterRequest request) {
		
		User user=new User();
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		
		user=urepo.save(user);
		
		UserDto dto=new UserDto();
		dto.setEmail(user.getEmail());
		dto.setUserId(user.getUserId());
		dto.setCreatedAt(user.getCreatedAt());
	
		return dto;
	}

}
