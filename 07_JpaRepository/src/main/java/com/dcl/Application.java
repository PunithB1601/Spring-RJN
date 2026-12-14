package com.dcl;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.dcl.entity.Product;
import com.dcl.repository.ProductRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ProductRepository prepo=SpringApplication.run(Application.class, args).getBean(ProductRepository.class);

		Product p1=new Product();
		p1.setProductName("Pen");
		p1.setPrice(10.0);
		p1.setBrand("Cello");
		p1.setCategory("Stationary");
		prepo.save(p1);
	}
}
