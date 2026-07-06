package com.example.arunn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.arunn.model.Employee;
import com.example.arunn.service.EmployeeService;

@Controller
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	@GetMapping("/")
	public String root() {
		return "redirect:/home";
	}
	@GetMapping("/home")
	public String home() {
		return "home";
	}
	@GetMapping("/insert")
    public String insertPage() {
        return "insert";
    }
	@GetMapping("/update")
	public String updatePage() {
		return "update";
	}
	
	@GetMapping("/delete")
	public String deletepage() {
		return "delete";
	}
	
	@GetMapping("/view")
	public String view(Model model) {
		List<Employee> list=service.getEmp();
		model.addAttribute("employees",list);
		return "view";
	}
	
	@PostMapping("/save")
	public String saveEmployee(Employee emp,Model model) {
		String message=service.inserting(emp);
		model.addAttribute("message",message);
		return "result";
	}
	@PostMapping("/updateEmployee")
	public String updateEmployee(Employee emp,Model model) {
		String message=service.updating(emp);
		model.addAttribute("message",message);
		return "result";
	}
	@PostMapping("/deleteEmployee") 
	public String deleteEmployee(Employee emp, Model model) { 
		String msg = service.deleting(emp.getId()); 
		model.addAttribute("message", msg); 
		return "result"; 
	}
}
