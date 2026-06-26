package com.wip.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class RegularDiscount implements DiscountService{

	@Override
	public void applyDiscount() {
		System.out.println("Regular Discount 5% applied");
		
	}

}
