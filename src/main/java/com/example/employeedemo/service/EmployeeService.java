package com.example.employeedemo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employeedemo.exception.RequestNotFoundException;
import com.example.employeedemo.model.Employee;
import com.example.employeedemo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    public Employee getEmployeeById(int id){
        return employeeRepository.findById(id)
                        .orElseThrow(() -> new RequestNotFoundException("Id not found"));
    }

    public List<Employee> getEmployeesByDepartment(String department){
        return employeeRepository.findByDepartment(department);
    }

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public String deleteEmployee(int id){
        if(!employeeRepository.existsById(id)){
            throw new RequestNotFoundException("Id not found");
        }
        employeeRepository.deleteById(id);
        return "Employee with id : "+id+" deleted";
    }

    public Employee updateEmployee(int id, Employee employee){
        Employee existEmployee = employeeRepository.findById(id)
                    .orElseThrow(()-> new RequestNotFoundException("Id not found"));

        if(employee.getName()!= null){
            existEmployee.setName(employee.getName());
        }
        if(employee.getDepartment() !=  null){
            existEmployee.setDepartment(employee.getDepartment());
        }
        if(employee.getAge() != null){
            existEmployee.setAge(employee.getAge());
        }
        return employeeRepository.save(existEmployee);
    }
}
