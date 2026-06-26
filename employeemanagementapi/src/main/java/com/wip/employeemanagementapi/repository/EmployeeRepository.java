package com.wip.employeemanagementapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wip.employeemanagementapi.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}