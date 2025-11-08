package com.example.employee_management.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;
	
	public List<Employee> getAllEmployees(){
		return repository.findAll();
		
	}
	public Optional<Employee> getEmployeeById(Long id) {
		return repository.findById(id);
	}
	public Employee addEmployee(Employee employee) {
		return repository.save(employee);
	}
	public Employee updateEmployee(Long id,Employee newData) {
		Employee emp=repository.findById(id).orElse(null);
		if(emp !=null) {
			emp.setName(newData.getName());
			emp.setDepartment(newData.getDepartment());
			emp.setSalary(newData.getSalary());
			return repository.save(emp);
			}
		return null;
		
	}
	public void deleteEmployee(Long id) {
		repository.deleteById(id);
	}
	

}
