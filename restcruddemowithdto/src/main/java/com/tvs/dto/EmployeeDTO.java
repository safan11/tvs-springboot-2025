package com.tvs.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class EmployeeDTO {

    private int id;
    private String name;
    private String dept;
    private int age;
    private double salary;
    private String loanEligible;
    

    
}