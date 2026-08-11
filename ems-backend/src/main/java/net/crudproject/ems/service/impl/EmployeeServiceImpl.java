package net.crudproject.ems.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import net.crudproject.ems.dto.EmployeeDto;
import net.crudproject.ems.entity.Employee;
import net.crudproject.ems.mapper.EmployeeMapper;
import net.crudproject.ems.repository.EmployeeRepository;
import net.crudproject.ems.service.EmployeeService;

@Service
//@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		// TODO Auto-generated method stub
		Employee employee = EmployeeMapper.maptoEmployee(employeeDto);
		Employee savedEmployee = employeeRepository.save(employee);

		return EmployeeMapper.maptoEmployeeDto(savedEmployee);
	}

}
