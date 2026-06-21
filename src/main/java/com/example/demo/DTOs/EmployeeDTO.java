package com.example.demo.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;
    @NotNull(message = "Name cannot be Null")
    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Email(message = "Email is Invalid...")
    private String email;

    private String role;

    private Boolean isActive;

    @Min(value = 40000)
    private Long Salary;
}
