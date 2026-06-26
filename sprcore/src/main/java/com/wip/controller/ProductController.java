package com.wip.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.wip.model.Product;
import com.wip.service.ProductService;

@Controller
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	public void displayProduct() {
		Product prod = productService.fetchProduct();
		System.out.println(prod);
	}

}
