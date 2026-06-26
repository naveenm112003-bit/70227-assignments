package com.wip.demoreactspr.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wip.demoreactspr.dto.CustomerDto;
import com.wip.demoreactspr.service.CustomerService;
import com.wip.demoreactspr.service.CustomerServiceImpl;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	
	@Autowired
	private CustomerServiceImpl customerService;
	
	@PostMapping("/addCust")
	public Mono<CustomerDto> saveCustomer(@RequestBody Mono<CustomerDto> dtoMono){
		
		return customerService.saveCustomer(dtoMono);
	}
	
	@GetMapping("/getAllCust")
	public Flux<CustomerDto> getAllCustomers(){
		
		return customerService.getAllCustomers();
	}

	@GetMapping("/getACust/{id}")
	public Mono<CustomerDto> getACustomer(@PathVariable Long id){
		
		return customerService.getCustomer(id);
	}
	
	@PutMapping("/updateCust/{id}")
	public Mono<CustomerDto> saveCustomer(@PathVariable Long id , @RequestBody Mono<CustomerDto> dtoMono){
		
		return customerService.updateCustomer(id, dtoMono);
	}
	
	
	@DeleteMapping("/deleteCust/{id}")
	public Mono<Void> saveCustomer(@PathVariable Long id){
		
		return customerService.deleteCustomer(id);
	}
}





