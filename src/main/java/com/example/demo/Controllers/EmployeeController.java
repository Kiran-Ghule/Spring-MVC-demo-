package com.example.demo.Controllers;

import com.example.demo.Entites.Employees;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/MyEmployees")
public class EmployeeController {

    @PostMapping(path="/Post")
    public ResponseEntity<Employees>  createEmployee(@RequestBody @Valid Employees employee) {

    }


}
