package com;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext(Demo_Configuration.class);
		Product_DAO dao = ioc.getBean(Product_DAO.class);

		Product p = new Product();
		p.setId(205);
		p.setName("MotherBoard");
		p.setPrice(10000);
		dao.saveProduct(p);

		dao.getAllProducts();

		dao.removeProductById(200);

		Product updated = new Product();
		updated.setName("SmartPhone");
		updated.setPrice(25000);
		dao.updateProductById(201, updated);

	}
}
