package com.example.employee_management_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee_management_api.model.Employee;

@Service
public class EmpolyeeService {
    
    private List<Employee> employees = new ArrayList<>();

    public EmpolyeeService() {
        // Sample data
        employees.add(new Employee(1, "John Doe", "Engineering", 275000));
        employees.add(new Employee(2, "Jane Smith", "Marketing", 65000));
        employees.add(new Employee(3, "Mike Johnson", "Sales", 70000));
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }
}
