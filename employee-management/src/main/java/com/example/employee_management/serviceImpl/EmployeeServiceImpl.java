package com.example.employee_management.serviceImpl;

import com.example.employee_management.exception.EmployeeNotFoundException;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import com.example.employee_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public Object getEmployeeById(long employeeId) {
        if(employeeRepository.findById(employeeId).isEmpty())
            throw new EmployeeNotFoundException("Requested Employee Not Exist");
        return employeeRepository.findById(employeeId);
    }

    @Override
    public String createEmployee(Employee employee) {
        employeeRepository.save(employee);
        return "Employee Created Successfully";
    }

    @Override
    public String updateEmployee(Employee employee) {
        employeeRepository.save(employee);
        return "Employee Updated Successfully";
    }

    @Override
    public String deleteEmployeeById(long employeeId) {
        employeeRepository.deleteById(employeeId);
        return "Employee Deleted Successfully";
    }
}
