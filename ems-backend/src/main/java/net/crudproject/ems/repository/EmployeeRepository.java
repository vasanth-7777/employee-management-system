package net.crudproject.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.crudproject.ems.entity.Employee;

public interface EmployeeRepository  extends JpaRepository<Employee, Long>{

}
