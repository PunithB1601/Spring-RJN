package com.dcl.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer empId;
	
	@NotBlank(message = "Name cannot be empty!")
	private String empName;
	
	@Size(min = 10, max = 15, message = "Phone number must contain 10 digits")
	@NotBlank(message = "Phone number cannot be empty")
	private String empPhone;
	
	@Email(message = "Enter the valid Email Id")
	@NotBlank(message = "Email Id cannot be empty")
	private String empMailId;
	
}
