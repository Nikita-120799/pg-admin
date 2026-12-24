package com.pg.auth_service.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.pg.auth_service.entity.Employee;
import com.pg.auth_service.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private final EmployeeRepository empRepositoty;

	public EmployeeService(EmployeeRepository empRepositoty) {
		this.empRepositoty = empRepositoty;
	}

	public Employee getEmpById(Long id) {
		return empRepositoty.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
	}

	public Employee createEmployee(Employee emp) {
		return empRepositoty.save(emp);
	}

	public Employee updateEmpById(Long id, Employee emp) {

		Employee existingEmp = empRepositoty.findById(id)
				.orElseThrow(() -> new RuntimeException("The Employee with provided id is not found"));

		existingEmp.setName("Nikita");
		existingEmp.setDept("IT");
		existingEmp.setSalary(903467.00);

		return empRepositoty.save(existingEmp);
	}

	public void deleteEmployeeById(Long id) {

		Employee del = empRepositoty.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with the given id"));

		empRepositoty.delete(del);

	}

}
