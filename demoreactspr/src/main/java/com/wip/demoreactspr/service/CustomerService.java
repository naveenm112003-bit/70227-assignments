package com.wip.demoreactspr.service;

import com.wip.demoreactspr.dto.CustomerDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface CustomerService {
	public Mono<CustomerDto> saveCustomer(Mono<CustomerDto> dtoMono);
	public Flux<CustomerDto> getAllCustomers();
	public Mono<CustomerDto> getCustomer(Long id);
	public Mono<CustomerDto> updateCustomer(Long id,Mono<CustomerDto> dtoMono);
	public Mono<Void> deleteCustomer(Long id); 
	
	
}