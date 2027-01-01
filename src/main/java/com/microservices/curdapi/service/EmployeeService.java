package com.microservices.curdapi.service;

import com.microservices.curdapi.entity.Employee;
import com.microservices.curdapi.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    //create Employee
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // reterived employee
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    // reterive employee by id
    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(()->
                        new RuntimeException(
                                "Employee not found with id"+ id));
    }


}
