package com.adarsh.employee_management_system.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adarsh.employee_management_system.dto.EmployeeRequestDTO;
import com.adarsh.employee_management_system.dto.EmployeeResponseDTO;
//import com.adarsh.employee_management_system.entity.Employee;
import com.adarsh.employee_management_system.service.EmployeeService;

import jakarta.validation.Valid;


@RestController 
@RequestMapping ("/api/employees")

public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    //Create
    @PostMapping ("/create")

    public ResponseEntity<EmployeeResponseDTO> creatEmployee(@Valid @RequestBody EmployeeRequestDTO employee){
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(employee));
    }

    // Get All
    @GetMapping ("/get")
    public List<EmployeeResponseDTO> getAllEmployees() {   
        return employeeService.getAllEmployees();
    }

    //Get By Id
    @GetMapping ("/get/{id}")
    public EmployeeResponseDTO getEmployeeById(@PathVariable Long id){
        return employeeService.getEmployeeById(id);
    }

    //Update 
    @PutMapping ("/update/{id}")
   
    public EmployeeResponseDTO updateEmployee(  @PathVariable Long id,@Valid @RequestBody EmployeeRequestDTO employeeDetails){
        return employeeService.updatEmployee(id, employeeDetails);
    }

    // Delete 
    @DeleteMapping ("/delete/{id}")
    public  ResponseEntity<Void> deletEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
