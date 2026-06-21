package com.example.demo.Controllers;

import com.example.demo.DTOs.EmployeeDTO;
import com.example.demo.Entites.Employees;
import com.example.demo.Services.EmpService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path="/MyEmployees")
public class EmployeeController {

    private final EmpService empService;

    public EmployeeController(EmpService empService) {
        this.empService = empService;
    }

    @PostMapping(path="/Post")
    public ResponseEntity<EmployeeDTO>  createEmployee(@RequestBody @Valid EmployeeDTO employee) {
        EmployeeDTO employee1=empService.save(employee);
        return new  ResponseEntity<>(employee1,HttpStatus.CREATED);
    }

    @GetMapping(path="/Get/All")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        return ResponseEntity.ok(empService.findAll());
    }

    @GetMapping(path="/Get/{empid}")
    public ResponseEntity<EmployeeDTO>  getEmployee(@PathVariable long empid) {
        return new ResponseEntity<>(empService.findById(empid), HttpStatus.FOUND);
    }

    @PutMapping(path="/Put/{empid}")
    public ResponseEntity<EmployeeDTO>  updateEmployee( @PathVariable long empid, @RequestBody EmployeeDTO employeeDTO ) {
        return ResponseEntity.ok(empService.updateFullById(employeeDTO,empid));
    }

    @DeleteMapping(path="/Delete")
    public ResponseEntity<Boolean>  deleteEmployee(@RequestParam(required = true, name = "empid") long empid) {
        return ResponseEntity.ok(empService.deleteById(empid));
    }

    @PatchMapping(path="/Patch/{empid}")
    public ResponseEntity<EmployeeDTO>  patchEmployee(@RequestBody Map<String, Object> map, @PathVariable long empid) {
        return new ResponseEntity<>(empService.updateById(empid,map),HttpStatus.ACCEPTED);
    }


}
