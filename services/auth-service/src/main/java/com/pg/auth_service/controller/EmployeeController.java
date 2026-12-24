package com.pg.auth_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pg.auth_service.entity.Employee;
import com.pg.auth_service.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	private final EmployeeService empService;

	public EmployeeController(EmployeeService empService) {
		this.empService = empService;
	}

	@GetMapping("/{id}")
	public Employee getEmpById(@PathVariable Long id) {
		return empService.getEmpById(id);
	}

	@PostMapping
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee emp) {
		Employee savedEmp = empService.createEmployee(emp);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedEmp);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmpById(@PathVariable Long id, @Valid @RequestBody Employee emp) {
		Employee updatedEmp = empService.updateEmpById(id, emp);

		return ResponseEntity.ok(updatedEmp);
	}

	public ResponseEntity<Void> deleteEmployeeById(@PathVariable Long id) {
		empService.deleteEmployeeById(id);

		return ResponseEntity.noContent().build();
	}

}
