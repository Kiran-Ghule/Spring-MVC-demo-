package com.example.demo.Entites;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.actuate.endpoint.jmx.JmxEndpointsSupplier;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employees {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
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
