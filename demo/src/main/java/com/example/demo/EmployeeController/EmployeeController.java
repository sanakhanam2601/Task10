package com.example.demo.EmployeeController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/employees")
@RestController
public class EmployeeController {

    @GetMapping
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    @GetMapping("/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Displaying employee with ID: " + id;
    }

    @PostMapping
    public String addEmployee(@RequestBody String employee) {
        return "Employee added successfully: " + employee;
    }

    @PutMapping("/{id}")
    public String updateSalary(@PathVariable int id,
                              @RequestBody String salary) {
        return "Salary of employee " + id + " updated successfully: " + salary;
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee with ID " + id + " deleted successfully";
    }
}