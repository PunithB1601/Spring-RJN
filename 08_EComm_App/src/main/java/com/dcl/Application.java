package com.dcl;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.dcl.entity.Cart;
import com.dcl.entity.Orders;
import com.dcl.entity.Profile;
import com.dcl.entity.Role;
import com.dcl.entity.User;
import com.dcl.enums.RoleName;
import com.dcl.repository.CartRepository;
import com.dcl.repository.OrdersRepository;
import com.dcl.repository.ProfileRepository;
import com.dcl.repository.RoleRepository;
import com.dcl.repository.UserRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(Application.class, args);
		ProfileRepository prepo=context.getBean(ProfileRepository.class);
		UserRepository urepo=context.getBean(UserRepository.class);
		CartRepository crepo=context.getBean(CartRepository.class);
		RoleRepository rrepo=context.getBean(RoleRepository.class);
		OrdersRepository orepo=context.getBean(OrdersRepository.class);
		
		//	User u1=new User();
	//	u1.setEmail("raghu@gmail.com");
	//	u1.setPassword("raghu123");
	//	u1=urepo.save(u1);
		
	//	User u2=new User();
	//	u2.setEmail("murali@gmail.com");
	//	u2.setPassword("murali123");
	//	u2=urepo.save(u2);
		
	/*	Profile p1=new Profile();
		p1.setFirstName("Raghu");
		p1.setLastName("Gowda");
		p1.setPhone("1231231234");
		p1.setDob(LocalDate.of(2000, 01, 01));
		p1.setUser(urepo.findById(1).orElse(null));
		p1=prepo.save(p1);
		
		Profile p2=new Profile();
		p2.setFirstName("Murali");
		p2.setLastName("Rao");
		p2.setPhone("1234567890");
		p2.setDob(LocalDate.of(2005, 02, 02));
		p2.setUser(urepo.findById(2).orElse(null));
		p2=prepo.save(p2);
	*/
		/**
		Cart c1=new Cart();
		c1.setQuantity(2);
		c1.setTotalPriceOfProduct(100.0);
		c1.setFinalAmount(100.0);
		c1.setUser(urepo.findById(1).orElse(null));
		
		c1=crepo.save(c1);
	**/
		//Profile p=prepo.findById(1).orElse(null);
		
		
	//	Cart c=crepo.findById(1).orElse(null);
	//	System.out.println(c.getUser().getProfile().getFirstName());
		
	//	Role r=new Role();
	//	r.setRoleName(RoleName.CUSTOMER);
	//	r=rrepo.save(r);
		
		//User u1=urepo.findById(1).orElse(null);
		//Role r1=rrepo.findById(1).orElse(null);
		//User u2=urepo.findById(2).orElse(null);
		
		//Role r1=rrepo.findById(1).orElse(null);
		
		Orders o1=orepo.findById(1).orElse(null);
		
		//u1.setRole(null);
		//u2.setRole(null);
		
		//urepo.saveAll(Arrays.asList(u1,u2));
				
		
	}

}
