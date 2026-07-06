package com.example.arunn;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.arunn.model.Employee;
import com.example.arunn.service.EmployeeService;

@RestController
public class RestApiController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/viewemployees")
    public List<Employee> getemp() {
        return service.getEmp();
    }

    @PostMapping("/saveemployee")
    public String saveemployee(@RequestBody Employee emp) {
        return service.inserting(emp);
    }

    @PutMapping("/updateemployee")
    public String updateEmployee(@RequestBody Employee emp) {
        return service.updating(emp);
    }

    @DeleteMapping("/deleteemployee/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleting(id);
    }
}