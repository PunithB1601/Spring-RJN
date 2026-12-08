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
	
		/**
		List<Product> products = Arrays.asList(

			    new Product(1, "Laptop", 55000.0, "Dell", "Electronics"),
			    new Product(2, "Smartphone", 25000.0, "Samsung", "Electronics"),
			    new Product(3, "Headphones", 2500.0, "Sony", "Electronics"),
			    new Product(4, "Keyboard", 1500.0, "Logitech", "Accessories"),
			    new Product(5, "Mouse", 800.0, "HP", "Accessories"),

			    new Product(6, "Shoes", 2500.0, "Adidas", "Footwear"),
			    new Product(7, "Sandals", 1000.0, "Crocs", "Footwear"),
			    new Product(8, "Loafers", 1500.0, "Skechers", "Footwear"),
			    new Product(9, "T-Shirt", 799.0, "Puma", "Clothing"),
			    new Product(10, "Jeans", 1999.0, "Levis", "Clothing"),

			    new Product(11, "Wrist Watch", 4500.0, "Fossil", "Accessories"),
			    new Product(12, "Backpack", 1800.0, "Wildcraft", "Bags"),
			    new Product(13, "Water Bottle", 500.0, "Milton", "Home Appliances"),
			    new Product(14, "Mixer Grinder", 3500.0, "Philips", "Home Appliances"),
			    new Product(15, "Refrigerator", 28000.0, "LG", "Home Appliances"),

			    new Product(16, "Television", 42000.0, "Sony", "Electronics"),
			    new Product(17, "Washing Machine", 22000.0, "Samsung", "Home Appliances"),
			    new Product(18, "Office Chair", 6500.0, "Green Soul", "Furniture"),
			    new Product(19, "Study Table", 7500.0, "Wakefit", "Furniture"),
			    new Product(20, "Camera", 35000.0, "Canon", "Electronics")
			);
		
		prepo.saveAll(products);
		**/
	/**	//Pagenation
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter the pageNum:");
			Integer pageNum=sc.nextInt();
			Pageable p=PageRequest.of(pageNum-1, 5);
			
			prepo.findAll(p).forEach(System.out::println);
	**/
		
		
		// Sorting 
		Sort s=Sort.by("category").ascending().and(Sort.by("brand").descending());
				//Sort s2=s1.descending();
				
				prepo.findAll(s).forEach(System.out::println);
	}

}
