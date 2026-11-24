package com.adarsh.employee_management_system.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class EmployeeRequestDTO {
    @NotBlank 
    @Size(min = 2 , max = 50)
    private String firstName;

    @NotBlank 
    @Size (min = 2 , max = 50)
    private String lastName;
    
    @NotBlank 
    @Email 
    private String email;

    @NotBlank
    @Pattern (regexp = "^\\d{3}-\\d{3}-\\d{4}$", message = "Phone number must follow XXX-XXX-XXXX format" )
    private String phone;

    @NotBlank 
    @Size (min = 2 , max = 100)
    private String jobTitle;

    @NotNull 
    @PositiveOrZero 
    private BigDecimal salary;

    @NotNull 
    @PastOrPresent 
    private LocalDate joiningDate;
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getJobTitle() {
        return jobTitle;
    }
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }
    public BigDecimal getSalary() {
        return salary;
    }
    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
    public LocalDate getJoiningDate() {
        return joiningDate;
    }
    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }
    
}
