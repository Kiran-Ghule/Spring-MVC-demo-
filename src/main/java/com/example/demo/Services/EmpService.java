package com.example.demo.Services;

import com.example.demo.DTOs.EmployeeDTO;
import com.example.demo.Entites.Employees;
import com.example.demo.Exceptions.NotFoundException;
import com.example.demo.Repositories.EmployeeRepo;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmpService {

    private final EmployeeRepo employeeRepo;
    private final ModelMapper modelMapper;

    public  EmpService(EmployeeRepo employeeRepo, ModelMapper modelMapper) {
        this.employeeRepo = employeeRepo;
        this.modelMapper = modelMapper;
    }



    public EmployeeDTO save( EmployeeDTO employee) {
        Employees emp;
        emp=employeeRepo.save(modelMapper.map(employee, Employees.class));

        return modelMapper.map(emp, EmployeeDTO.class);
    }

    public Boolean isPresent(Long id)
    {
        return employeeRepo.existsById(id);
    }

    public EmployeeDTO findById(Long id) {
        Employees employees = employeeRepo.findById(id).orElseThrow(()->new NotFoundException("Employee not found"));

        return modelMapper.map(employees, EmployeeDTO.class);
    }

    public List<EmployeeDTO> findAll() {
        List<Employees> employees = employeeRepo.findAll();
        List<EmployeeDTO> list = employees.stream()
                .map(emp -> modelMapper.map(emp, EmployeeDTO.class))
                .collect(Collectors.toList());

        return list;
    }

    public EmployeeDTO updateFullById(EmployeeDTO employee, Long id) {
        Employees emp = modelMapper.map(employee, Employees.class);
        emp.setId(id);
        employeeRepo.save(emp);
        return modelMapper.map(emp, EmployeeDTO.class);
    }

    public Boolean deleteById(Long id) {
        if(!isPresent(id))
         throw  new NotFoundException("Employee not found") ;

        employeeRepo.deleteById(id);
        return true;
    }

    public EmployeeDTO updateById(Long id, Map<String, Object> map) {
        if(!isPresent(id))
            throw  new NotFoundException("Employee not found");

        Employees emp = employeeRepo.findById(id).get();
        map.forEach( (key,val) -> {
            Field field=ReflectionUtils.findField(Employees.class, key);
            field.setAccessible(true);
            ReflectionUtils.setField(field, emp,val);
        });

        employeeRepo.save(emp);
        return modelMapper.map(emp, EmployeeDTO.class);
    }
}
