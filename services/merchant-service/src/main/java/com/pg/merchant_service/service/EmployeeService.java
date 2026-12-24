package com.pg.merchant_service.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.pg.merchant_service.entity.Employee;
import com.pg.merchant_service.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private final MerchantService merchantService;
	private EmployeeRepository employeeRepository;

	public EmployeeService(EmployeeRepository employeeRepository, MerchantService merchantService) {
		this.employeeRepository = employeeRepository;
		this.merchantService = merchantService;

	}

	public Employee getEmpById(Long id) {
		return employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with this id"));
	}

	public Employee createEmployee(Employee employee) {
		return employeeRepository.save(employee);

	}

	public Employee updateEmployee(Employee employee, Long id) {
		Employee existing = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee is not found to modify"));

		existing.setEmp_name("Neha");
		existing.setDept("IT");
		existing.setSalary(90000.23);

		return employeeRepository.save(existing);

	}

	public void deleteById(Long id)
	{
		Employee emp = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with the given id"));
		 employeeRepository.delete(emp);

	}


}
