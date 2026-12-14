package com.dcl.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.dcl.entity.Customer;
import com.dcl.entity.Profile;
import com.dcl.repo.CustomerRepository;
import com.dcl.repo.ProfileRepository;

import jakarta.transaction.Transactional;

@Component
public class TestRunner implements CommandLineRunner{

	@Autowired
	private CustomerRepository crepo;
	
	@Autowired
	private ProfileRepository prepo;
	
	@Transactional
	@Override 
	public void run(String... args) throws Exception {
		
		Customer c1=new Customer();
		c1.setCustomerId(1);
		c1.setCustomerName("Ramu");
		c1.setEmail("ramu@gmail.com");
		c1=crepo.save(c1);
		
	//	int i=10/0;
	/**	
		Profile p1=new Profile();
		p1.setFirstName("Raju");
		p1.setLastName("Gowda");
		p1.setPhone("1234512344");
		p1.setCustomer(c1);
		p1=prepo.save(p1);
	**/
	}

}
