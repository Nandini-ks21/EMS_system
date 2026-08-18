package com.jsp.Emp_mng_sys.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Table(name = "emp")
@Data
public class Employee {

    @Id
    private String id;

    @NotBlank(message = "name cannot be null , empty , space")
    private String name;

    @Email(message = "enter valid email")
    @NotBlank(message = "email cannot be null , empty , space")
    private String email;

    @Positive(message = "salary should be grater than zero")
    private Double salary;

    @NotBlank(message = "email cannot be null , empty , space")
    private String dept;
}