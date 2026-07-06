package com.example.arunn.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.arunn.model.Employee;
import com.example.arunn.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired 
	private EmployeeRepository repo;
	public String inserting(Employee emp) {
		repo.save(emp);
		return "Inserted Successfully";
	}
	public String updating(Employee emp) {
		if(repo.existsById(emp.getId())) {
			emp.setSalary(emp.getSalary());
			return "Updated Successfully";			
		}
		return "No Id is found";
	}
	public String deleting(int id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return "User Successfully Deleted";
		}
		return "no id is found";
	}
	public List<Employee> getEmp(){
		return repo.findAll();
	}
//	public Employee getid(int id) {
//		Employee emp=repo.findById(id);
//	}
//	@Autowired
//	private EmployeeRepository repo;
//	public String inserting(Employee emp) {
//		return repo.joiningemployee(emp);
//	}
//	public String updating(Employee emp) {
//		return repo.updateEmployee(emp);
//	}
//	public String deleting(int id) {
//		return repo.deleteEmployee(id);
//	}
//	public List<Employee> getEmp(){
//		return repo.getAllEmployees();
//	}
}