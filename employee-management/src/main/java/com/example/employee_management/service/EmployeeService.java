package com.example.employee_management.service;

import com.example.employee_management.model.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployee();
    Object getEmployeeById(long employeeId);
    String createEmployee(Employee employee);
    String updateEmployee(Employee employee);
    String deleteEmployeeById(long employeeId);

}
