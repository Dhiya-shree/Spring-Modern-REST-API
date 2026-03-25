package com.mvc.employees.controller;

import com.mvc.employees.entity.Employee;
import com.mvc.employees.request.EmployeeRequest;
import com.mvc.employees.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
@Tag(name="Employee REST endpoints",description = "CRUD ops on employee")
public class EmployeeController {

    final private EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Operation(summary = "Get all employees",description = "Retrieve list of all employees")
    public List<Employee> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Operation(description = "Retrieve a specific user details",summary = "Get a employee")
    public Employee getEmployee(@PathVariable @Min(1) long id){
        Employee employee=service.findById(id);
        return employee;
    }

    @PostMapping("/")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "create a employee",description = "Save a new employee")
    public Employee addEmployee(@Valid@RequestBody EmployeeRequest request){
        Employee employee=service.save(request);
        return employee;
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    @Operation(summary = "Update employee",description = "change a employee details")
    public Employee updateEmployee(@Valid @RequestBody EmployeeRequest employeeRequest,
                                   @PathVariable @Min(1) long id){
        Employee employee=service.update(id,employeeRequest);
        return employee;
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "delete employee",description = " Delete a specific employee")
    public ResponseEntity deleteEmployee(@PathVariable @Min(1) long id){
        service.deleteById(id);
        return  ResponseEntity.ok(HttpStatus.ACCEPTED);
    }
}
