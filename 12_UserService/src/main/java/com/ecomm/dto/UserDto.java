package com.ecomm.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UserDto {

	private String email;
	
	private Integer userId;
	
	private LocalDateTime createdAt;
}
