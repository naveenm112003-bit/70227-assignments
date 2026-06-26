package com.wip.employeemanagementapi.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wip.employeemanagementapi.dto.EmployeeDto;
import com.wip.employeemanagementapi.entity.Employee;
import com.wip.employeemanagementapi.exception.EmployeeNotFoundException;
import com.wip.employeemanagementapi.repository.EmployeeRepository;
import com.wip.employeemanagementapi.util.EmployeeConverter;

@Service
public class EmployeeServiceImpl
		implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public EmployeeDto createEmployee(
			EmployeeDto employeeDto) {

		Employee employee =
				EmployeeConverter.toEntity(employeeDto);

		Employee savedEmployee =
				employeeRepository.save(employee);

		return EmployeeConverter.toDto(savedEmployee);
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {

		List<Employee> empList =
				employeeRepository.findAll();

		return empList.stream()
				.map(EmployeeConverter::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public EmployeeDto getEmployeeById(Long id) {

		Employee emp =
				employeeRepository.findById(id)
				.orElseThrow(() ->
				new EmployeeNotFoundException("Employee not found with id : " + id));

		return EmployeeConverter.toDto(emp);
	}

	@Override
	public EmployeeDto updateEmployee(
			Long id,
			EmployeeDto employeeDto) {

		Employee employee =
				employeeRepository.findById(id)
				.orElseThrow(() ->
				new EmployeeNotFoundException("Employee not found with id : " + id));

		employee.setName(employeeDto.getName());
		employee.setEmail(employeeDto.getEmail());
		employee.setSalary(employeeDto.getSalary());
		employee.setDepartment(
				employeeDto.getDepartment());
		employee.setAge(employeeDto.getAge());

		Employee updatedEmployee =
				employeeRepository.save(employee);

		return EmployeeConverter.toDto(updatedEmployee);
	}

	@Override
	public void deleteEmployee(Long id) {

		Employee employee =
				employeeRepository.findById(id)
				.orElseThrow(() ->
				new EmployeeNotFoundException("Employee not found with id : " + id));

		employeeRepository.delete(employee);
	}
}