package com.pg.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pg.auth_service.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {


}
