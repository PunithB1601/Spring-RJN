package com.ecomm.service;

import com.ecomm.dto.UserDto;
import com.ecomm.request.UserRegisterRequest;

public interface UserService {

	public UserDto register(UserRegisterRequest request);
	
	
}
