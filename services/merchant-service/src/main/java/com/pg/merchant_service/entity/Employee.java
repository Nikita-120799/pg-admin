package com.pg.merchant_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	String emp_name;
	String dept;
	double salary;

	public Employee() {
	}

	public Employee(Long id, String emp_name, String dept, double salary) {
		super();
		this.id = id;
		this.emp_name = emp_name;
		this.dept = dept;
		this.salary = salary;
	}

	public Long getId() {
		return id;
	}

	public Long setId(Long id) {
		return this.id = id;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public String setEmp_name(String emp_name) {
		return this.emp_name = emp_name;
	}

	public String getDept() {
		return dept;
	}

	public String setDept(String dept) {
		return this.dept = dept;
	}

	public double getSalary() {
		return salary;
	}

	public double setSalary(double salary) {
		return this.salary = salary;
	}



}
