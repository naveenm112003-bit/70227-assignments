package com.wip.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service

public class FestivalDiscount implements DiscountService {

	@Override
	public void applyDiscount() {
		System.out.println("Applied  Festival Discount : 15%");
		
	}

}
