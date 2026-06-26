package com.wip.demoreactspr.util;

import com.wip.demoreactspr.dto.CustomerDto;
import com.wip.demoreactspr.entity.Customer;

import reactor.core.publisher.Mono;

public class CustomerConverter {

	public static Customer toEntity(CustomerDto dto) {

		Customer customer = new Customer();
		customer.setCid(dto.getCid());
		customer.setName(dto.getName());
		customer.setAge(dto.getAge());
		customer.setAddress(dto.getAddress());

		return customer;

	}

	public static CustomerDto toDto(Customer customer) {

		CustomerDto dto = new CustomerDto();
		dto.setCid(customer.getCid());
		dto.setName(customer.getName());
		dto.setAge(customer.getAge());
		dto.setAddress(customer.getAddress());
		return dto;

	}
}