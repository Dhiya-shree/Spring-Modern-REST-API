package com.mvc.employees.service;

import com.mvc.employees.dao.EmployeeRepository;
import com.mvc.employees.entity.Employee;
import com.mvc.employees.request.EmployeeRequest;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository){
        this.repository=repository;
    }


    @Override
    public List<Employee> findAll() {
        return repository.findAll();
    }

    @Override
    public Employee findById(long id) {
        Optional<Employee> employee=repository.findById(id);
        return employee.orElseThrow(()->new RuntimeException("Employee not found"));
    }

    @Transactional
    @Override
    public Employee save(EmployeeRequest employeeRequest) {
        Employee employee=convertToEmployee(-1,employeeRequest);
        return repository.save(employee);
    }

    @Transactional
    @Override
    public Employee update(long id, EmployeeRequest employeeRequest) {
        Employee employee=convertToEmployee(id,employeeRequest);
        return repository.save(employee);
    }

    @Override
    public Employee convertToEmployee(long id, EmployeeRequest employeeRequest) {
       Employee employee=new Employee(employeeRequest.getFirstName(),employeeRequest.getLastName(),employeeRequest.getMail());
       if(id!=-1){
           employee.setId(id);
       }
       return  employee;
    }

    @Transactional
    @Override
    public void deleteById(long id) {
      repository.deleteById(id);
    }
}
