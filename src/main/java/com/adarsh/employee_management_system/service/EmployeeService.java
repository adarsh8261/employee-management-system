package com.adarsh.employee_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.adarsh.employee_management_system.dto.EmployeeRequestDTO;
import com.adarsh.employee_management_system.dto.EmployeeResponseDTO;
import com.adarsh.employee_management_system.entity.Employee;
import com.adarsh.employee_management_system.repository.EmployeeRepository;

@Service 
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDTO){
        Employee employee = mapToEntity(requestDTO);

        Employee savedEmployee  = employeeRepository.save(employee);

        return mapToResponseDTO(savedEmployee);
    }
    private EmployeeResponseDTO mapToResponseDTO(Employee savedEmployee) {
        EmployeeResponseDTO employeeResponseDTO = new EmployeeResponseDTO();

        employeeResponseDTO.setId(savedEmployee.getId());
        employeeResponseDTO.setFirstName(savedEmployee.getFirstName());
        employeeResponseDTO.setLastName(savedEmployee.getLastName());
        employeeResponseDTO.setEmail(savedEmployee.getEmail());
        employeeResponseDTO.setJobTitle(savedEmployee.getJobTitle());
        employeeResponseDTO.setJoiningDate(savedEmployee.getJoiningDate());
        employeeResponseDTO.setPhone(savedEmployee.getPhone());
        employeeResponseDTO.setSalary(savedEmployee.getSalary());

        return employeeResponseDTO;
    }
    private Employee mapToEntity(EmployeeRequestDTO requestDTO) {
        Employee employee = new Employee();

        employee.setFirstName( requestDTO.getFirstName());
        employee.setLastName(requestDTO.getLastName());
        employee.setEmail(requestDTO.getEmail());
        employee.setPhone(requestDTO.getPhone());
        employee.setJobTitle(requestDTO.getJobTitle());
        employee.setSalary(requestDTO.getSalary());
        employee.setJoiningDate(requestDTO.getJoiningDate());
        return employee;
    }
    public List<EmployeeResponseDTO> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();

        return employees.stream().map(this :: mapToResponseDTO).toList();
    }
    public EmployeeResponseDTO getEmployeeById(Long id) {
       Employee employee= employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with id : " +id));
       return mapToResponseDTO(employee);
    }

    public EmployeeResponseDTO updatEmployee(Long id , EmployeeRequestDTO employeeDetails){
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee Not found with id: " +id));

        employee.setFirstName(employeeDetails.getFirstName());
        employee.setLastName(employeeDetails.getLastName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setPhone(employeeDetails.getPhone());
        employee.setJobTitle(employeeDetails.getJobTitle());
        employee.setJoiningDate(employeeDetails.getJoiningDate());
        employee.setSalary(employeeDetails.getSalary());
        
       Employee employee2 = employeeRepository.save(employee);
       return mapToResponseDTO(employee2);

    }

    public void deleteEmployee(Long id){
        if(!employeeRepository.existsById(id)){
            throw new RuntimeException("Employee not found with id : " +id);
        }
        employeeRepository.deleteById(id);
    }
   
}
