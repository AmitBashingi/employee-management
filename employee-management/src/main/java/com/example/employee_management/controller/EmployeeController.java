package com.example.employee_management.controller;

import com.example.employee_management.model.Employee;
import com.example.employee_management.response.ResponseHandler;
import com.example.employee_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<Object> getAllEmployee(){

        return ResponseHandler.responseBuilder("Requested details are given below",
                HttpStatus.OK,employeeService.getAllEmployee()) ;
    }
    @GetMapping("{employeeId}")
    public Object getEmployeeById(@PathVariable long employeeId){
        return employeeService.getEmployeeById(employeeId);
    }

    @PostMapping
    public String createEmployee(@RequestBody Employee employee){
        System.out.println("POST API called");
         employeeService.createEmployee(employee);
        return "Success";
    }

    @PutMapping
    public String updateEmployee(@RequestBody Employee employee){
        return employeeService.updateEmployee(employee);
    }
    @DeleteMapping("{employeeId}")
    public  String deleteEmployeeById(@PathVariable long employeeId){
        return employeeService.deleteEmployeeById(employeeId);
    }
}
