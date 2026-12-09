package com.dcl;

import java.time.LocalDate;
import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.dcl.entity.Cart;
import com.dcl.entity.OrderItem;
import com.dcl.entity.Orders;
import com.dcl.entity.Product;
import com.dcl.entity.Profile;
import com.dcl.entity.Role;
import com.dcl.entity.User;
import com.dcl.enums.RoleName;
import com.dcl.repository.CartRepository;
import com.dcl.repository.OrderItemRepository;
import com.dcl.repository.OrdersRepository;
import com.dcl.repository.ProductRepository;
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
		ProductRepository prrepo=context.getBean(ProductRepository.class);
		OrderItemRepository oirepo=context.getBean(OrderItemRepository.class);
		
		Orders o2=new Orders();
		User u=urepo.findById(1).orElse(null);
		o2.setUser(u);
		
		OrderItem item1=new OrderItem();
		Product shirt=prrepo.findById(2).orElse(null);
		item1.setProduct(shirt);
		item1.setQuantity(2);
		item1.setTotalAmountPerProduct(shirt.getPrice()*item1.getQuantity());
		
		OrderItem item2=new OrderItem();
		Product pant=prrepo.findById(3).orElse(null);
		item2.setProduct(pant);
		item2.setQuantity(3);
		item2.setTotalAmountPerProduct(pant.getPrice()*item2.getQuantity());
		
		o2.setFinalAmount(item1.getTotalAmountPerProduct()+item2.getTotalAmountPerProduct());
		o2=orepo.save(o2);
		
		item1.setOrder(o2);
		item2.setOrder(o2);
		
		oirepo.save(item1);
		oirepo.save(item2);
	}

}
