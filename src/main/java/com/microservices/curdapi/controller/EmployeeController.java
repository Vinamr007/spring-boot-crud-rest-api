package com.microservices.curdapi.controller;

import com.microservices.curdapi.entity.Employee;
import com.microservices.curdapi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //create employee
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody  Employee employee) {
        Employee savedEmployee= employeeService.createEmployee(employee);

        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee() {
        return ResponseEntity.ok().body(employeeService.getAllEmployee());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        return ResponseEntity.ok( employeeService.getEmployeeById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployeeById
            (@PathVariable Long id,
             @Valid @RequestBody Employee employee){
        Employee updateEmployee=
                employeeService.updateEmployee(id , employee);
        return ResponseEntity.ok(updateEmployee);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Employee> deleteEmployeeById(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().build();
    }

}
