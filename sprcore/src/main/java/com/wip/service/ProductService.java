package com.wip.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.wip.model.Product;
import com.wip.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	@Qualifier("festivalDiscount")
	private DiscountService discountService;
	
	
	public Product fetchProduct() {
		Product product = productRepository.getProduct();
		discountService.applyDiscount();
		return product;
	}
}
