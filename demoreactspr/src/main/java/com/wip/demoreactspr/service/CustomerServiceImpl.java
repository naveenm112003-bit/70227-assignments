package com.wip.demoreactspr.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wip.demoreactspr.dto.CustomerDto;
import com.wip.demoreactspr.entity.Customer;
import com.wip.demoreactspr.repository.CustomerRepository;
import com.wip.demoreactspr.util.CustomerConverter;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public Mono<CustomerDto> saveCustomer(Mono<CustomerDto> dtoMono) {

		return dtoMono.map(CustomerConverter::toEntity).flatMap(customerRepository::save).map(CustomerConverter::toDto);
	}

	@Override
	public Flux<CustomerDto> getAllCustomers() {

		return customerRepository.findAll().map(CustomerConverter::toDto);
	}

	@Override
	public Mono<CustomerDto> getCustomer(Long id) {

		return customerRepository.findById(id).map(CustomerConverter::toDto);
	}

	@Override
	public Mono<CustomerDto> updateCustomer(Long id, Mono<CustomerDto> dtoMono) {

		return customerRepository.findById(id)
				.flatMap(existingCust -> {
					return dtoMono.map(dto -> {
						Customer customer = CustomerConverter.toEntity(dto);
						customer.setCid(id);
						return customer;
					}).flatMap(cust -> {
						return customerRepository.save(cust);

					}).map(cus -> {
						return CustomerConverter.toDto(cus);

					});

			});
	}

	@Override
	public Mono<Void> deleteCustomer(Long id) {

		return customerRepository.deleteById(id);
	}

}