package com.wip.employeemanagementapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class EmployeeDto {

	private Long id;

	@NotBlank(message = "Name is mandatory")
	@Size(min = 3,
	message = "Name must contain minimum 3 characters")
	private String name;

	@NotBlank(message = "Email is mandatory")
	@Email(message = "Invalid email format")
	private String email;

	@Positive(message = "Salary must be positive")
	@Min(value = 1001,
	message = "Salary must be greater than 1000")
	private Double salary;

	@NotBlank(message = "Department is mandatory")
	private String department;

	@Min(value = 18,
	message = "Age must be minimum 18")
	@Max(value = 60,
	message = "Age must be maximum 60")
	private Integer age;

	public EmployeeDto() {
		super();
	}

	public EmployeeDto(Long id,
			String name,
			String email,
			Double salary,
			String department,
			Integer age) {

		super();

		this.id = id;
		this.name = name;
		this.email = email;
		this.salary = salary;
		this.department = department;
		this.age = age;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "EmployeeDto [id=" + id + ", name=" + name + ", email=" + email + ", salary=" + salary + ", department="
				+ department + ", age=" + age + "]";
	}

	
}